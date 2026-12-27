package irvine.oeis.a397;

import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A397451 Decimal expansion of Sum_{k&gt;=1} sigma(k) * log(k) / k^4, where sigma(k) is the sum of divisors of k (A000203).
 * @author Gregory Morse
 */
public class A397451 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397451() {
    super(0, Zeta.zeta(4).multiply(Zeta.zeta(3))
      .multiply(new PrimeLogSum(4, false).add(new PrimeLogSum(3, false))));
  }
}
