package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A112239 Matrix logarithm of triangle A111595.
 * @author Gregory Morse
 */
public class A112239 extends LambdaTriangle {

  /** Construct the sequence. */
  public A112239() {
    super(0, (n, k) -> {
      if (n.equals(k)) {
        return Z.ZERO;
      }
      return n - k == 1 ? Z.valueOf(-(long) n * k) : Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(k)).divide2();
    });
  }
}
