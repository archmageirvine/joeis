package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A131240 T(n,k) = 2*A046854(n,k) - I.
 * @author Gregory Morse
 */
public class A131240 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A131240() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(k).equals(Z.valueOf(n)) ? Z.ONE : Functions.BINOMIAL.z(new Q(Z.valueOf(n).add(k),
        2).floor(), Z.valueOf(k)).multiply(2));
  }
}
