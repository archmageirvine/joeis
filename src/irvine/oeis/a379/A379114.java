package irvine.oeis.a379;

import irvine.oeis.FilterPositionSequence;

/**
 * A379114
 * @author Gregory Morse
 */
public class A379114 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A379114() {
    super(1, 1, new A379113(), v -> !v.isOne());
  }
}
