package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A341216
 * @author Gregory Morse
 */
public class A341216 extends Triangle {

  /** Construct the sequence. */
  public A341216() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final int step = n + 2;
    int r = 1;
    for (int size = 2; size <= k + 1; ++size) {
      final int victim = step % size;
      if (victim != 0 && victim <= r) {
        ++r;
      }
    }
    return Z.valueOf(r);
  }
}
