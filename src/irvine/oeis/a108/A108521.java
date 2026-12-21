package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.tree.SeriesReducedTrees;

/**
 * A108521 Number of rooted trees with n generators.
 * @author Gregory Morse
 */
public class A108521 extends SeriesReducedTrees {

  @Override
  protected Z advance() {
    return mN == 1 ? Z.ONE : mAs.get(mN - 1);
  }
}
