package irvine.oeis.a196;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A196759 Decimal expansion of the slope (negative) at the point of tangency of the curves y=1/x and y=c*sin(x), where c is given by A196758.
 * @author Gregory Morse
 */
public class A196759 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A196759() {
    super(0, new A196504().getCR().square().inverse());
  }
}
