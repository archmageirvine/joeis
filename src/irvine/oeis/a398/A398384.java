package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398384 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * binomial(2*k,k) * H(k) / (k * 4^k), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A398384 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398384() {
    super(0, CR.valueOf(-2).multiply(CrFunctions.POLYLOG.cr(2, CR.SQRT2.multiply(2).subtract(3))));
  }
}
