package irvine.oeis.a375;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a018.A018252;

/**
 * A375926 Numbers k such that A018252(k+1) = A018252(k) + 1. In other words, the k-th nonprime number is 1 less than the next.
 * @author Gregory Morse
 */
public class A375926 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A375926() {
    super(1, 1, new DifferenceSequence(new A018252()), 1);
  }
}
