package irvine.oeis.a093;

import irvine.oeis.FilterPositionSequence;

/**
 * A093686 In binary representation: numbers occurring at least once in their factorial.
 * @author Gregory Morse
 */
public class A093686 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A093686() {
    super(1, 1, new A093684(), n -> !n.isZero());
  }
}
