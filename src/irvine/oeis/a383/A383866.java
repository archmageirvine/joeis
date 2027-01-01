package irvine.oeis.a383;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.InfinitaryAliquotSequence;
import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A383866 The sum of divisors d of n having the property that for every prime p dividing n the p-adic valuation of d is either 0 or an infinitary divisor of the p-adic valuation of n.
 * @author Gregory Morse
 */
public class A383866 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A383866() {
    super(1, (p, e) -> {
      Z sum = Z.ONE;
      for (final Z d : InfinitaryAliquotSequence.infinitaryDivisors(Jaguar.factor(e))) {
        sum = sum.add(p.pow(d.intValueExact()));
      }
      return sum;
    });
  }
}
