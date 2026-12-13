package irvine.oeis.a394;

import irvine.oeis.FilterPositionSequence;

/**
 * A394532 Numbers k such that every abelian group of order k appears as a group of units of the ring Z/mZ for at least one m.
 * @author Gregory Morse
 */
public class A394532 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A394532() {
    super(1, new A394390(), 0);
  }
}
