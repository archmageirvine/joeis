package irvine.oeis.a228;

import irvine.oeis.FilterPositionSequence;

/**
 * A228088 Numbers n for which there is a unique k which satisfies n = k + wt(k), where wt(k) (A000120) gives the number of 1's in binary representation of nonnegative integer k.
 * @author Gregory Morse
 */
public class A228088 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A228088() {
    super(1, 0, new A228085(), 1);
  }
}
