package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.tree.SeriesReducedTrees;

/**
 * A141268 Number of phylogenetic rooted trees with n unlabeled objects.
 * @author Gregory Morse
 */
public class A141268 extends SeriesReducedTrees {

  @Override
  protected Z advance() {
    return Z.ONE;
  }
}
