package irvine.oeis.a402;

import irvine.oeis.FilterPositionSequence;

/**
 * A402597 Numbers that have no p^p-factors and whose least prime factor appears with multiplicity 1.
 * @author Gregory Morse
 */
public class A402597 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A402597() {
    super(1, 1, new A402596(), 1);
  }
}
