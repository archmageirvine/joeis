package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A178916 Triangular array a(n,k) read by rows: nextprime(k*n!)-k*n!. For 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A178916 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A178916() {
    super(1, 1, 1, (n, k) -> {
      final Z t = Functions.FACTORIAL.z(n).multiply(k);
      return Functions.NEXT_PRIME.z(t).subtract(t);
    });
  }
}
