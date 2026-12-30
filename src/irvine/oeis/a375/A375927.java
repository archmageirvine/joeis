package irvine.oeis.a375;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005117;

/**
 * A375927 Numbers k such that A005117(k+1) - A005117(k) = 1. In other words, the k-th squarefree number is 1 less than the next.
 * @author Gregory Morse
 */
public class A375927 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A375927() {
    super(1, 1, new DifferenceSequence(new A005117()), 1);
  }
}
