package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A362885 Array read by ascending antidiagonals: A(n, k) = (1 + 2*n)*k^n.
 * @author Gregory Morse
 */
public class A362885 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A362885() {
    super(0, 0, 0, 1, (n, k) -> Z.TWO.multiply(n).add(1).multiply(Z.valueOf(k).pow(n)));
  }
}
