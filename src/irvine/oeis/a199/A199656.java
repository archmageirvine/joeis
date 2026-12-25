package irvine.oeis.a199;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A199656 Triangular array read by rows, T(n,k) is the number of functions from {1,2,...,n} into {1,2,...,n} with maximum value of k.
 * @author Gregory Morse
 */
public class A199656 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A199656() {
    super(1, 1, 1, (n, k) -> Z.valueOf(k).pow(n).subtract(Z.valueOf(k).subtract(1).pow(n)));
  }
}
