package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A121662 Triangle read by rows: T(i,j) for the recurrence T(i,j) = (T(i-1,j) + 1)*i.
 * @author Gregory Morse
 */
public class A121662 extends Triangle {

  /** Construct the sequence. */
  public A121662() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return get(n - 1, k).add(1).multiply(n + 1);
  }
}
