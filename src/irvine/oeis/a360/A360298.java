package irvine.oeis.a360;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A360298 Irregular triangle (an infinite binary tree) read by rows. The tree has root node 1 in row n = 1. For n &gt; 1, each node with value m in row n-1 has a left child with value m / n if n divides m, and a right child with value m * n.
 * @author Gregory Morse
 */
public class A360298 extends Sequence1 {

  private List<Z> mRow = List.of(Z.ONE);
  private int mN = 1;
  private int mK;

  static void children(final Z m, final int n, final Consumer<Z> output) {
    if (m.mod(n) == 0) {
      output.accept(m.divide(n));
    }
    output.accept(m.multiply(n));
  }

  @Override
  public Z next() {
    if (mK == mRow.size()) {
      ++mN;
      final List<Z> row = new ArrayList<>();
      for (final Z m : mRow) {
        children(m, mN, row::add);
      }
      mRow = row;
      mK = 0;
    }
    return mRow.get(mK++);
  }
}
