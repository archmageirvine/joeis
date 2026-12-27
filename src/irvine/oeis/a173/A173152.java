package irvine.oeis.a173;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A173152 Triangle T(n,m) read by rows: T(n,0)=T(n,n)=1, else T(n,m) = binomial(n,m) + 2^(2*n-3)*binomial(n-2,m-1).
 * @author Gregory Morse
 */
public class A173152 extends LambdaTriangle {
  /** Construct the sequence. */
  public A173152() {
    super(0, (n, k) -> k == 0 || k.equals(n) ? Z.ONE : Binomial.binomial(n, k).add(Binomial.binomial(n - 2, k - 1).shiftLeft(2L * n - 3)));
  }
}
