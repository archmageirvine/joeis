package irvine.oeis.a379;

import irvine.oeis.FilterPositionSequence;

/**
 * A379839 Numbers that are the sum + product of some multiset of positive integers &gt; 1. Nonzeros of A379669.
 * @author Gregory Morse
 */
public class A379839 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A379839() {
    super(1, 1, new A379669().skip(1), k -> !k.isZero());
  }
}
