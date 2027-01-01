package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A121682 Triangle read by rows: T(i,j) = (T(i-1,j) + i)*i.
 * @author Gregory Morse
 */
public class A121682 extends LambdaTriangle {

  /** Construct the sequence. */
  public A121682() {
    super(1, 1, 1, (n, k) -> {
      Z t = Z.ZERO;
      for (int i = k; i <= n; ++i) {
        t = t.add(i).multiply(i);
      }
      return t;
    });
  }
}
