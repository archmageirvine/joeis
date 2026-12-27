package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A169629 Array T(n,k) read by antidiagonals: T(n,k) = Sum_{v=1..n, v odd} binomial(n,v)*k^v.
 * @author Gregory Morse
 */
public class A169629 extends LambdaTriangle {

  /** Construct the sequence. */
  public A169629() {
    super(1, 1, 1, (n, k) -> Z.valueOf(k + 1L).pow(n + 1 - k)
      .subtract(Z.valueOf(1L - k).pow(n + 1 - k)).divide2());
  }
}
