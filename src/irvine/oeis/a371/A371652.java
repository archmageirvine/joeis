package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371652 a(n) = (Sum_{k=0..n-1}(145*k^2+104*k+18)*C(2k,k)*C(3k,k)^2/(2k+1))/(6n*(2n-1)*C(3n,n)).
 * @author Gregory Morse
 */
public class A371652 extends LambdaSequence {

  /** Construct the sequence. */
  public A371652() {
    super(1, n -> {
      final Q value = Rationals.SINGLETON.sum(0, Z.valueOf(n).subtract(1).longValueExact(), k -> new Q(Z.valueOf(k)
        .square().multiply(145).add(Z.valueOf(104).multiply(k)).add(18)
        .multiply(Functions.BINOMIAL.z(Z.TWO.multiply(k), Z.valueOf(k)))
        .multiply(Functions.BINOMIAL.z(Z.THREE.multiply(k), Z.valueOf(k)).square()), Z.TWO
        .multiply(k).add(1))).divide(Z.SIX.multiply(n).multiply(Z.TWO.multiply(n)
        .subtract(1)).multiply(Functions.BINOMIAL.z(Z.THREE.multiply(n), Z.valueOf(n))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
