package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197015 Decimal expansion of the shortest distance from x axis through (3,4) to y axis.
 * @author Gregory Morse
 */
public class A197015 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197015() {
    super(1, CR.NINE.pow(CR.ONE_THIRD).add(CR.valueOf(16).pow(CR.ONE_THIRD)).pow(3).sqrt());
  }
}
