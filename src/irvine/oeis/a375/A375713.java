package irvine.oeis.a375;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a361.A361102;

/**
 * A375713 Indices of consecutive non-prime-powers (A361102) differing by 1. Numbers k such that the k-th and (k+1)-th non-prime-powers differ by just one.
 * @author Gregory Morse
 */
public class A375713 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A375713() {
    super(1, 1, new DifferenceSequence(new A361102()), 1);
  }
}
