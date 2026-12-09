package irvine.oeis.a266;

import irvine.oeis.base.BinaryRunLengthSequence;

/**
 * A266151 Take the binary representation of n, increase each run of 1's by one 1 if the length of run is odd, otherwise, if length of run is even, remove one 1. a(n) is the decimal equivalent of the result.
 * @author Gregory Morse
 */
public class A266151 extends BinaryRunLengthSequence {

  /** Construct the sequence. */
  public A266151() {
    super(0, null, k -> (k & 1) == 0 ? k - 1 : k + 1, k -> k);
  }
}
