package irvine.oeis.a287;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A287618 Triangle read by rows: T(j,k) is the number of distinct edge segments in a j X k rectangular grid.
 * @author Gregory Morse
 */
public class A287618 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A287618() {
    super(1, 1, 1, (j, k) -> Z.valueOf((j + 1L) / 2 + (j.equals(k) ? 0 : (k + 1L) / 2)));
  }
}
