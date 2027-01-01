package irvine.oeis.a369;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A369500 Decimal expansion of Sum_{k=-oo..oo} 1/(2^(k/2)+2^(-k/2)).
 * @author Gregory Morse
 */
public class A369500 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A369500() {
    super(1, RapidRealSum.sum(0, false, k -> CR.ONE.shiftLeft(k).divide(CR.ONE.shiftLeft(2 * k).add(1))
      .add(CR.SQRT2.shiftLeft(k).divide(CR.ONE.shiftLeft(2 * k + 1).add(1))).divide(2)).multiply(4).subtract(CR.HALF));
  }
}
