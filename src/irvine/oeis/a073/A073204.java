package irvine.oeis.a073;

import irvine.math.z.Z;
import irvine.util.Permutation;

/**
 * A073204 Array of LCMs-of-cycle-lengths sequences for the table A073200.
 * @author Gregory Morse
 */
public class A073204 extends A073201 {

  @Override
  protected Z statistic(final int[] p) {
    return Permutation.order(p);
  }
}
