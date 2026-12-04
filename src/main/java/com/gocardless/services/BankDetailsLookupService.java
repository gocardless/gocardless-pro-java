package com.gocardless.services;

import com.gocardless.http.*;
import com.gocardless.resources.BankDetailsLookup;

/**
 * Service class for working with bank details lookup resources.
 *
 * Look up the name and reachability of a bank account.
 */
public class BankDetailsLookupService {
    private final HttpClient httpClient;

    /**
     * Constructor. Users of this library should have no need to call this - an instance of this
     * class can be obtained by calling
     * {@link com.gocardless.GoCardlessClient#bankDetailsLookups() }.
     */
    public BankDetailsLookupService(HttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /**
     * Performs a bank details lookup. As part of the lookup, a modulus check and reachability check
     * are performed.
     * 
     * For UK (Bacs) and Eurozone (SEPA) bank accounts, where an account holder name is provided
     * (and an account number, a sort code or an IBAN are already present), we run Payer Name
     * Verification to check that the account holder name matches the bank account details held by
     * the relevant bank. If there is no match, the endpoint will return a 422 - validation error on
     * account_holder_name: "Account holder name does not match bank account details provided".
     * 
     * Otherwise, the result is returned in <code>payer_name_verification_result</code>:
     * 
     * <ul>
     * <li><code>full</code>: the name matches the name held by the bank.</li>
     * <li><code>close</code>: the name is a close but not exact match. Whether a name counts as
     * close is decided by the payer's bank, so it can vary from bank to bank.</li>
     * <li><code>cannot_perform_verification</code>: the check was attempted but could not be
     * completed, for example because the bank does not support it or did not respond in time.</li>
     * <li><code>null</code>: no check was performed, because the scheme does not support Payer Name
     * Verification or no account holder name was provided.</li>
     * </ul>
     * <em>Sandbox:</em> Payer Name Verification is simulated in sandbox rather than run against the
     * bank. To trigger each result, use the test bank details from the <a href=
     * "https://docs.gocardless.com/docs/developer-resources/scenario-simulators#payer-name-verification">testing
     * instructions</a> and set <code>account_holder_name</code> to <code>full match</code>,
     * <code>close
    * match</code>, <code>no match</code> or <code>cannot perform verification</code> (not case
     * sensitive). With any other name, no check is performed.
     * 
     * If your request returns an
     * <a href="https://docs.gocardless.com/docs/api-reference/responses-and-errors">error</a> or
     * the <code>available_debit_schemes</code> attribute is an empty array, you will not be able to
     * collect payments from the specified bank account. GoCardless may be able to collect payments
     * from an account even if no <code>bic</code> is returned.
     * 
     * Bank account details may be supplied using
     * <a href="https://docs.gocardless.com/docs/api-reference/local-bank-details">local details</a>
     * or an IBAN.
     * 
     * <em>ACH scheme</em> For compliance reasons, an extra validation step is done using a
     * third-party provider to make sure the customer's bank account can accept Direct Debit. If a
     * bank account is discovered to be closed or invalid, the customer is requested to adjust the
     * account number/routing number and succeed in this check to continue with the flow.
     * 
     * <em>Note:</em> Usage of this endpoint is monitored. If your organisation relies on GoCardless
     * for modulus or reachability checking but not for payment collection, please get in touch.
     */
    public BankDetailsLookupCreateRequest create() {
        return new BankDetailsLookupCreateRequest(httpClient);
    }

    /**
     * Request class for {@link BankDetailsLookupService#create }.
     *
     * Performs a bank details lookup. As part of the lookup, a modulus check and reachability check
     * are performed.
     * 
     * For UK (Bacs) and Eurozone (SEPA) bank accounts, where an account holder name is provided
     * (and an account number, a sort code or an IBAN are already present), we run Payer Name
     * Verification to check that the account holder name matches the bank account details held by
     * the relevant bank. If there is no match, the endpoint will return a 422 - validation error on
     * account_holder_name: "Account holder name does not match bank account details provided".
     * 
     * Otherwise, the result is returned in <code>payer_name_verification_result</code>:
     * 
     * <ul>
     * <li><code>full</code>: the name matches the name held by the bank.</li>
     * <li><code>close</code>: the name is a close but not exact match. Whether a name counts as
     * close is decided by the payer's bank, so it can vary from bank to bank.</li>
     * <li><code>cannot_perform_verification</code>: the check was attempted but could not be
     * completed, for example because the bank does not support it or did not respond in time.</li>
     * <li><code>null</code>: no check was performed, because the scheme does not support Payer Name
     * Verification or no account holder name was provided.</li>
     * </ul>
     * <em>Sandbox:</em> Payer Name Verification is simulated in sandbox rather than run against the
     * bank. To trigger each result, use the test bank details from the <a href=
     * "https://docs.gocardless.com/docs/developer-resources/scenario-simulators#payer-name-verification">testing
     * instructions</a> and set <code>account_holder_name</code> to <code>full match</code>,
     * <code>close
    * match</code>, <code>no match</code> or <code>cannot perform verification</code> (not case
     * sensitive). With any other name, no check is performed.
     * 
     * If your request returns an
     * <a href="https://docs.gocardless.com/docs/api-reference/responses-and-errors">error</a> or
     * the <code>available_debit_schemes</code> attribute is an empty array, you will not be able to
     * collect payments from the specified bank account. GoCardless may be able to collect payments
     * from an account even if no <code>bic</code> is returned.
     * 
     * Bank account details may be supplied using
     * <a href="https://docs.gocardless.com/docs/api-reference/local-bank-details">local details</a>
     * or an IBAN.
     * 
     * <em>ACH scheme</em> For compliance reasons, an extra validation step is done using a
     * third-party provider to make sure the customer's bank account can accept Direct Debit. If a
     * bank account is discovered to be closed or invalid, the customer is requested to adjust the
     * account number/routing number and succeed in this check to continue with the flow.
     * 
     * <em>Note:</em> Usage of this endpoint is monitored. If your organisation relies on GoCardless
     * for modulus or reachability checking but not for payment collection, please get in touch.
     */
    public static final class BankDetailsLookupCreateRequest
            extends PostRequest<BankDetailsLookup> {
        private String accountHolderName;
        private String accountNumber;
        private String bankCode;
        private String branchCode;
        private String countryCode;
        private String iban;

        /**
         * The account holder name associated with the account number (if available). If provided
         * for a UK or Eurozone bank account, Payer Name Verification is performed.
         */
        public BankDetailsLookupCreateRequest withAccountHolderName(String accountHolderName) {
            this.accountHolderName = accountHolderName;
            return this;
        }

        /**
         * Bank account number - see
         * <a href="https://docs.gocardless.com/docs/api-reference/local-bank-details">local
         * details</a> for more information. Alternatively you can provide an <code>iban</code>.
         */
        public BankDetailsLookupCreateRequest withAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
            return this;
        }

        /**
         * Bank code - see
         * <a href="https://docs.gocardless.com/docs/api-reference/local-bank-details">local
         * details</a> for more information. Alternatively you can provide an <code>iban</code>.
         */
        public BankDetailsLookupCreateRequest withBankCode(String bankCode) {
            this.bankCode = bankCode;
            return this;
        }

        /**
         * Branch code - see
         * <a href="https://docs.gocardless.com/docs/api-reference/local-bank-details">local
         * details</a> for more information. Alternatively you can provide an <code>iban</code>.
         */
        public BankDetailsLookupCreateRequest withBranchCode(String branchCode) {
            this.branchCode = branchCode;
            return this;
        }

        /**
         * <a href=
         * "https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2#Officially_assigned_code_elements">ISO
         * 3166-1</a> alpha-2 code. Must be provided if specifying local details.
         */
        public BankDetailsLookupCreateRequest withCountryCode(String countryCode) {
            this.countryCode = countryCode;
            return this;
        }

        /**
         * International Bank Account Number. Alternatively you can provide
         * <a href="https://docs.gocardless.com/docs/api-reference/local-bank-details">local
         * details</a>.
         */
        public BankDetailsLookupCreateRequest withIban(String iban) {
            this.iban = iban;
            return this;
        }

        private BankDetailsLookupCreateRequest(HttpClient httpClient) {
            super(httpClient);
        }

        public BankDetailsLookupCreateRequest withHeader(String headerName, String headerValue) {
            this.addHeader(headerName, headerValue);
            return this;
        }

        @Override
        protected String getPathTemplate() {
            return "bank_details_lookups";
        }

        @Override
        protected String getEnvelope() {
            return "bank_details_lookups";
        }

        @Override
        protected Class<BankDetailsLookup> getResponseClass() {
            return BankDetailsLookup.class;
        }

        @Override
        protected boolean hasBody() {
            return true;
        }
    }
}
