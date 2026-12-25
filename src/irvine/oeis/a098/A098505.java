package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A098505 Numerators in inverse of a Catalan scaled binomial matrix.
 * @author Gregory Morse
 */
public class A098505 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A098505() {
    super(0, 0, 0, (n, k) -> new Q(Z.valueOf(n).add(1).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))), Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(n))).num());
  }
}
