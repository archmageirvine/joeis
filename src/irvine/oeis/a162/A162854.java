package irvine.oeis.a162;

import irvine.oeis.base.BinaryRunLengthSequence;

/**
 * A162854 Take the binary representation of n. Reduce by half the number of digits in every run (completely of either 0's or 1's) of an even number of digits. Double the number of digits in every run of an odd number of digits in the binary representation of n (where the added digits have the same value that makes up the rest of the run's digits). a(n) = the decimal equivalent of the result.
 * @author Gregory Morse
 */
public class A162854 extends BinaryRunLengthSequence {

  /** Construct the sequence. */
  public A162854() {
    super(1, null, k -> (k & 1) == 0 ? k / 2 : 2 * k, k -> (k & 1) == 0 ? k / 2 : 2 * k);
  }
}
