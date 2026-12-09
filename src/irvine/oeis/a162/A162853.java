package irvine.oeis.a162;

import irvine.oeis.base.BinaryRunLengthSequence;

/**
 * A162853 Take the binary representation of n. Reduce by one digit every run (completely of either 0's or 1's) of an even number of digits. Increase by one digit every run of an odd number of digits in the binary representation of n (where this added digit has the same value that makes up the rest of the run's digits). a(n) = the decimal equivalent of the result.
 * @author Gregory Morse
 */
public class A162853 extends BinaryRunLengthSequence {

  /** Construct the sequence. */
  public A162853() {
    super(0, null, k -> (k & 1) == 0 ? k - 1 : k + 1, k -> (k & 1) == 0 ? k - 1 : k + 1);
  }
}
