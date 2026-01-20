/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.exception;

/**
 * Base exception for all EvoEasyDSA related errors.
 */
public class EasyDSAException extends RuntimeException {
    public EasyDSAException(String message) {
        super(message);
    }

    public EasyDSAException(String message, Throwable cause) {
        super(message, cause);
    }
}
