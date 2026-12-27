package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A103690 Triangle read by rows: T(n,k)=binomial(n,k-1)*k^(k-1)*(n+1-k)^(n-k) (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A103690 extends LambdaTriangle {

  /** Construct the sequence. */
  public A103690() {
    super(1, 1, 1, (n, k) -> Functions.BINOMIAL.z(n, k - 1).multiply(Z.valueOf(k).pow(k - 1))
      .multiply(Z.valueOf(n + 1L - k).pow(n - k)));
  }
}
