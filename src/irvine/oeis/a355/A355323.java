package irvine.oeis.a355;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a007.A007063;
import irvine.oeis.a356.A356026;

/**
 * A355323 Numbers k such that A007063(k) = A356026(k).
 * @author Gregory Morse
 */
public class A355323 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A355323() {
    super(1, 1, new Combiner(new A007063(), new A356026(), Combiner.SUBTRACT), 0);
  }
}
