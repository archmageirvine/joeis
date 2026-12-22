package irvine.oeis.a136;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A136214 Triangle U, read by rows, where U(n,k) = Product_{j=k..n-1} (3*j+1) for n &gt; k with U(n,n) = 1.
 * @author Gregory Morse
 */
public class A136214 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A136214() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.product(k, Z.valueOf(n).subtract(1).longValueExact(), j -> Z.THREE.multiply(j)
        .add(1)));
  }
}
