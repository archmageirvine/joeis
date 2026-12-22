package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A095917 Unreduced numerator of Sum[k=1..n, -(-1)^k/(F(k)*F(k+1))], with F(i) = A000045(i) the Fibonacci numbers.
 * @author Gregory Morse
 */
public class A095917 extends LambdaSequence {

  /** Construct the sequence. */
  public A095917() {
    super(1, n -> {
      final Q v0 = Rationals.SINGLETON.sum(1, n, k -> new Q(Z.NEG_ONE.pow(k).negate().multiply(1), Functions.FIBONACCI.z(k)).divide(Functions.FIBONACCI.z(Z.valueOf(k).add(1))));
      final Z v1 = v0.den();
      final Z v2 = v0.num();
      final Q value = new Q(Integers.SINGLETON.product(1, n, k -> Functions.FIBONACCI.z(k)
        .multiply(Functions.FIBONACCI.z(Z.valueOf(k).add(1)))), v1).multiply(v2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
