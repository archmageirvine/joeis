package irvine.oeis.a085;

import irvine.math.cr.LogPrimeSum;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A085609 Decimal expansion of Sum_{p prime&gt;=2} log(p)/(p^2-p+1).
 * @author Gregory Morse
 */
public class A085609 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A085609() {
    // x^2/(1-x+x^2) = (x^2+x^3)/(1+x^3).
    super(0, LogPrimeSum.sum(k -> k % 3 == 1 ? 0 : (k + 1) % 6 < 3 ? -1 : 1));
  }
}
