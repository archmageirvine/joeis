package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A159841 Triangle T(n,k) = binomial(3*n+1, 2*n+k+1), read by rows.
 * @author Gregory Morse
 */
public class A159841 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A159841() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.THREE.multiply(n).add(1), Z.TWO.multiply(n).add(k).add(1)));
  }
}
