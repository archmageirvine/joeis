package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A337992 a(n) = Sum_{k=0..n} (n+1)*2^(n+k)*hypergeom([-n, k-n+1], [2], 1/2). Row sums of A337617.
 * @author Gregory Morse
 */
public class A337992 extends LambdaSequence {

  /** Construct the sequence. */
  public A337992() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.sum(0, n, k -> Z.valueOf(n).equals(Z.valueOf(k)) ? new Q(Z.ONE.shiftLeft(n)
        .multiply(Z.valueOf(2).pow(Z.valueOf(n).add(1)).subtract(1))) : new Q(Z.valueOf(2)
        .pow(Z.valueOf(2).multiply(k).add(1))).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n)
        .subtract(k).longValueExact(), j -> new Q(Z.NEG_ONE.pow(j)).multiply(new Q(Z.valueOf(2))
        .pow(Z.valueOf(n).subtract(k).subtract(j).longValueExact()))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(j)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(j).subtract(k),
        Z.valueOf(n))))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
