package irvine.oeis.a002;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A002439 Glaisher's T numbers.
 * @author Sean A. Irvine
 */
public class A002439 extends ShiftedEgfSequence {

  protected A002439(final int first, final int step) {
    super(0, first, step, "sin(2*x)/(2*cos(3*x))");
  }

  /** Construct the sequence. */
  public A002439() {
    this(1, 2);
  }
}
