package irvine.oeis.a073;

import irvine.math.z.Z;
import irvine.util.Permutation;

/**
 * A073202 Array of fix-count sequences for the table A073200.
 * @author Gregory Morse
 */
public class A073202 extends A073201 {

  @Override
  protected Z statistic(final int[] p) {
    return Z.valueOf(Permutation.fixedPoints(p));
  }
}
