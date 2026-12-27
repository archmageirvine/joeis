package irvine.oeis.a299;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A299115 Irregular triangle read by rows: n-th row gives binomial(n+d,d) mod n for prime divisors d of n &gt; 1.
 * @author Gregory Morse
 */
public class A299115 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A299115() {
    super(2, 2, n -> map(Jaguar.factor(n).toZArray(), d -> Binomial.binomial(Math.addExact(n, d.longValueExact()), d.longValueExact()).mod(Z.valueOf(n))));
  }
}
