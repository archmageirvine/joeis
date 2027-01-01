package irvine.oeis.a372;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A372479 Decimal expansion of Sum_{k&gt;=1} sqrt(k)*exp(-k/2).
 * @author Gregory Morse
 */
public class A372479 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A372479() {
    super(1, RapidRealSum.sum(0, false, k -> CR.valueOf(2L * k + 1).sqrt().multiply(CR.valueOf(-2L * k - 1).divide(2).exp())
      .add(CR.valueOf(2L * k + 2).sqrt().multiply(CR.valueOf(-k - 1).exp()))));
  }
}
