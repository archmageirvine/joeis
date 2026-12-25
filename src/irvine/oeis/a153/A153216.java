package irvine.oeis.a153;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A153216 A triangular sequence of powers ( suppressed powers) : t(n,m)=m^Sum[Floor[n/m^k], {k, 1, Infinity}].
 * @author Gregory Morse
 */
public class A153216 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A153216() {
    super(2, 2, 2, (n, m) -> {
      int e = 0;
      for (int q = n / m; q > 0; q /= m) {
        e += q;
      }
      return Z.valueOf(m).pow(e);
    });
  }
}
