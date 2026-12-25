package irvine.oeis.a244;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.math.cr.functions.EtaZeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A244000 Decimal expansion of the Bateman-Grosswald constant zeta(2/3)/zeta(2), a constant (negated) arising in the asymptotic evaluation of the number of square-full numbers (also called "powerful" numbers).
 * @author Gregory Morse
 */
public class A244000 extends DecimalExpansionSequence {
  private static final EtaZeta ETA = new EtaZeta();

  /** Construct the sequence. */
  public A244000() {
    super(1, ETA.cr(CR.TWO.divide(3)).negate().divide(CrFunctions.ZETA.cr(2)));
  }
}
