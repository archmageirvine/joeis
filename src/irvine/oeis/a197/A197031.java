package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197031 Decimal expansion of the shortest distance from x axis through (1,sqrt(2)) to y axis.
 * @author Gregory Morse
 */
public class A197031 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197031() {
    super(1, CR.ONE.add(CR.TWO.pow(CR.ONE_THIRD)).pow(3).sqrt());
  }
}
