package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197014 Decimal expansion of the shortest distance from x axis through (2,3) to y axis.
 * @author Gregory Morse
 */
public class A197014 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197014() {
    super(1, CR.FOUR.pow(CR.ONE_THIRD).add(CR.NINE.pow(CR.ONE_THIRD)).pow(3).sqrt());
  }
}
