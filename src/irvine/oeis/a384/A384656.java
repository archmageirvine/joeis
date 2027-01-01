package irvine.oeis.a384;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A384656 a(n) = Sum_{k=1..n} A051903(ugcd(n,k)), where ugcd(n,k) is the greatest divisor of k that is a unitary divisor of n.
 * @author Gregory Morse
 */
public class A384656 extends LambdaSequence {

  /** Construct the sequence. */
  public A384656() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).makeUnitary().divisors()) {
        sum = sum.add(Jaguar.factor(n / d.longValue()).unitaryPhi().multiply(Jaguar.factor(d).maxExponent()));
      }
      return sum;
    });
  }
}
