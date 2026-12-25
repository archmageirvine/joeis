package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A285867 Triangle T(n, k) read by rows: T(n, k) = S2(n, k)*k! + S2(n, k-1)*(k-1)! with the Stirling2 triangle S2 = A048993.
 * @author Gregory Morse
 */
public class A285867 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A285867() {
    super(0, 0, 0, (n, k) -> {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      return Functions.STIRLING2.z(n, k).multiply(Functions.FACTORIAL.z(k))
        .add(Functions.STIRLING2.z(n, k - 1).multiply(Functions.FACTORIAL.z(k - 1)));
    });
  }
}
