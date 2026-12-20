package irvine.oeis.a083;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A083349 Least positive integers not appearing previously such that the self-convolution cube-root of this sequence consists entirely of integers.
 * @author Sean A. Irvine
 */
public class A083349 extends Sequence0 {

  private final List<Z> mRoot = new ArrayList<>();
  private final List<Z> mSquare = new ArrayList<>();
  private final long[] mNext = {3, 4, 2};

  protected Z select(final Z cube, final Z root) {
    return cube;
  }

  @Override
  public Z next() {
    final int n = mRoot.size();
    if (n == 0) {
      mRoot.add(Z.ONE);
      mSquare.add(Z.ONE);
      return select(Z.ONE, Z.ONE);
    }
    // The unknown coefficient of the root contributes three times to its cube.
    Z square = Z.ZERO;
    Z cube = Z.ZERO;
    for (int j = 1; j < n; ++j) {
      square = square.add(mRoot.get(j).multiply(mRoot.get(n - j)));
      cube = cube.add(mRoot.get(j).multiply(mSquare.get(n - j)));
    }
    cube = cube.add(square);
    final int residue = cube.mod(Z.THREE).intValue();
    final Z term = Z.valueOf(mNext[residue]);
    mNext[residue] += 3;
    final Z root = term.subtract(cube).divide(3);
    mRoot.add(root);
    mSquare.add(square.add(root.multiply2()));
    return select(term, root);
  }
}
