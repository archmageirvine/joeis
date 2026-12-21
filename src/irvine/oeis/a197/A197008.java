package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197008 Decimal expansion of the shortest distance from x axis through (1,2) to y axis.
 * @author Gregory Morse
 */
public class A197008 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197008() {
    super(1, CR.ONE.add(CR.FOUR.pow(CR.ONE_THIRD)).pow(3).sqrt());
  }
}
