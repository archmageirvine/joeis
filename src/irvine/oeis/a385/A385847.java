package irvine.oeis.a385;

import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.a336.A336082;

/**
 * A385847 Decimal expansion of the length of the chord in a circle (in units of the diameter) that splits the area into one and two thirds.
 * @author Gregory Morse
 */
public class A385847 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A385847() {
    super(0, new A336082().getCR().divide(2).sin());
  }
}
