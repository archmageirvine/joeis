package irvine.oeis.a094;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A094415 Triangle T read by rows: dot product &lt;r,r-1,...,1&gt; * &lt;s+1,s+2,...,r,1,2,...,s&gt;.
 * @author Gregory Morse
 */
public class A094415 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A094415() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(n).add(1).multiply(Z.valueOf(n).add(2).multiply(Z.valueOf(n).add(3))
        .add(Z.valueOf(3).multiply(k).multiply(Z.valueOf(n).subtract(k).add(1)))), 6);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
