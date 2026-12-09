package irvine.oeis.a266;

import irvine.oeis.base.BinaryRunLengthSequence;

/**
 * A266150 Take the binary representation of n, increase each run of 0's by one 0 if the length of run is odd, otherwise, if length of run is even, remove one 0. a(n) is the decimal equivalent of the result.
 * @author Gregory Morse
 */
public class A266150 extends BinaryRunLengthSequence {

  /** Construct the sequence. */
  public A266150() {
    super(0, null, k -> k, k -> (k & 1) == 0 ? k - 1 : k + 1);
  }
}
