package irvine.oeis.a398;

import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A398011 Decimal expansion of Sum_{k&gt;=1} sigma_2(k) * log(k) / k^4, where sigma_2(k) is the sum of squares of divisors of k (A001157).
 * @author Gregory Morse
 */
public class A398011 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398011() {
    super(1, Zeta.zeta(4).multiply(Zeta.zeta(2))
      .multiply(new PrimeLogSum(4, false).add(new PrimeLogSum(2, false))));
  }
}
