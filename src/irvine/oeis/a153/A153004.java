package irvine.oeis.a153;

import irvine.oeis.DifferenceSequence;

/**
 * A153004 First differences of toothpick numbers A153003.
 * @author Gregory Morse
 */
public class A153004 extends DifferenceSequence {

  /** Construct the sequence. */
  public A153004() {
    super(1, new A153003());
  }
}
