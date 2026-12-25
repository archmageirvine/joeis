package irvine.oeis.a261;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A261720 Array of pyramidal (3-dimensional figurate numbers) read by antidiagonals.
 * @author Gregory Morse
 */
public class A261720 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A261720() {
    super(1, 1, 1, 1, (n, k) -> new Q(Z.valueOf(k).add(1).multiply(k).multiply(Z.valueOf(k).subtract(1).multiply(n).add(3)), 6).toZ());
  }
}
