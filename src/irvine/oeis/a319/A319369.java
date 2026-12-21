package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.SeriesReducedTrees;

/**
 * A319369 Number of series-reduced rooted trees with n leaves of n colors.
 * @author Gregory Morse
 */
public class A319369 extends LambdaSequence {

  /** Construct the sequence. */
  public A319369() {
    super(1, n -> new SeriesReducedTrees() {
      @Override
      protected Z advance() {
        return mN == 1 ? Z.valueOf(n) : Z.ZERO;
      }
    }.skip(n - 1).next());
  }
}
