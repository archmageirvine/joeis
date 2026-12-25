package irvine.oeis.a337;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A337991 Triangle read by rows: T(n,m) = Sum_{i=1..n} C(n,i-m)*C(n+m-i,i-1)*C(n+m-i,m)/n, with T(0,0)=1.
 * @author Gregory Morse
 */
public class A337991 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A337991() {
    super(0, 0, 0, (n, m) -> {
      if (n == 0) {
        return Z.ONE;
      }
      return Integers.SINGLETON.sum(1, n, j -> Binomial.binomial(n, j - m)
        .multiply(Binomial.binomial(n + m - j, j - 1))
        .multiply(Binomial.binomial(n + m - j, m))).divide(n);
    });
  }
}
