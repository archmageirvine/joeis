package irvine.oeis.a322;

import irvine.oeis.base.BinaryRunLengthSequence;

/**
 * A322149 In the binary representation of n, replace each run of k 0's (or 1's) with k^2 0's (or 1's).
 * @author Gregory Morse
 */
public class A322149 extends BinaryRunLengthSequence {

  /** Construct the sequence. */
  public A322149() {
    super(0, null, k -> k * k, k -> k * k);
  }
}
