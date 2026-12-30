package irvine.oeis.a376;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a024.A024619;

/**
 * A376600 Inflection or undulation points in the sequence of non-prime-powers inclusive (A024619).
 * @author Gregory Morse
 */
public class A376600 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376600() {
    super(1, 1, new DifferenceSequence(new DifferenceSequence(new A024619())), ZERO);
  }
}
