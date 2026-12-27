package irvine.oeis.a173;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A173885 Double q-form product triangle:q=3;c(n,q)=Product[(1 - q^i)*(1 - q^(i - 1)), {i, 2, n}];t(n,m,q)=c(n,q)/(c(m,q)*c(n-m,q)).
 * @author Gregory Morse
 */
public class A173885 extends LambdaTriangle {
  /** Construct the sequence. */
  public A173885() {
    super(0, (n, k) -> k == 0 || k.equals(n) ? Z.ONE : Binomial.gaussianBinomial(n, k, 3)
      .multiply(Binomial.gaussianBinomial(n - 1, k - 1, 3)).multiply(Z.valueOf(3).pow(n - k).subtract(1)).multiply2());
  }
}
