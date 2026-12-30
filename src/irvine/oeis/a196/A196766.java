package irvine.oeis.a196;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A196766 Decimal expansion of the slope (negative) at the point of tangency of the curves y=c/x and y=sin(x), where c is given by A196765.
 * @author Gregory Morse
 */
public class A196766 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A196766() {
    super(0, new A196504().getCR().cos().negate());
  }
}
