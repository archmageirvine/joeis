package irvine.oeis.a333;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A333202 Decimal expansion of arclength from (0,0) to (1,1) on y = x^2.
 * @author Gregory Morse
 */
public class A333202 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A333202() {
    super(1, CR.FIVE.sqrt().divide(2).add(ComputableReals.SINGLETON.asinh(CR.TWO).divide(4)));
  }
}
