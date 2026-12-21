package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A329940 Square array read by antidiagonals upwards: T(n,k) is the number of right unique relations between set A with n elements and set B with k elements.
 * @author Gregory Morse
 */
public class A329940 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A329940() {
    super(1, 1, 1, 1, (n, k) -> Z.valueOf(k).add(1).pow(n).subtract(1));
  }
}
