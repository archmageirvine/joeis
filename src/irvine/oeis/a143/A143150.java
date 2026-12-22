package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A143150 A triangle sequence based on the Folium of Descartes: x^3 + y^3 - 3*a*x*y.
 * @author Gregory Morse
 */
public class A143150 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A143150() {
    super(1, 1, 1, (n, k) ->
      Z.valueOf(n).pow(3).add(Z.valueOf(k).pow(3)).subtract(Z.THREE.multiply(n).multiply(k)));
  }
}
