package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A156786 The triangular sequence of symmetrical Lah numbers (A111596, A008297) : L(n, m) = (-1)^n* binomial(n,k)*binomial(n-1, k-1)*( (n-k)! + (n-k)*(k-1)! ), with L(0,0) = 2, L(n,0) = L(n,n) = (-1)^n.
 * @author Gregory Morse
 */
public class A156786 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A156786() {
    super(0, 0, 0, (n, k) -> {
      if (n == 0) {
        return Z.TWO;
      }
      final Z sign = Z.NEG_ONE.pow(n);
      if (k == 0 || k.equals(n)) {
        return sign;
      }
      return sign.multiply(Binomial.binomial(n, k)).multiply(Binomial.binomial(n - 1, k - 1))
        .multiply(Functions.FACTORIAL.z(n - k).add(Functions.FACTORIAL.z(k - 1).multiply(n - k)));
    });
  }
}
