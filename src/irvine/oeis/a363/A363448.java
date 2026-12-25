package irvine.oeis.a363;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A363448 Number of noncrossing partitions of the n-set with no pair of singletons {i} and {j} that can be merged into {i,j} and leave the partition a noncrossing partition.
 * @author Gregory Morse
 */
public class A363448 extends Sequence0 {

  private final ArrayList<Z> mF = new ArrayList<>();
  private final ArrayList<Z> mSquare = new ArrayList<>();
  private final ArrayList<Z> mCube = new ArrayList<>();

  private static Z coefficient(final ArrayList<Z> series, final int n) {
    return n >= 0 ? series.get(n) : Z.ZERO;
  }

  @Override
  public Z next() {
    final int n = mF.size();
    // Solve the cubic generating function one coefficient at a time.
    final Z f = (n <= 1 ? Z.ONE : Z.ZERO)
      .subtract(coefficient(mF, n - 1).multiply2()).subtract(coefficient(mF, n - 2).multiply(3))
      .add(coefficient(mSquare, n - 1).multiply2()).add(coefficient(mSquare, n - 2).multiply(3)).add(coefficient(mSquare, n - 3).multiply2())
      .subtract(coefficient(mCube, n - 2)).subtract(coefficient(mCube, n - 3).multiply2()).subtract(coefficient(mCube, n - 4));
    mF.add(f);
    Z square = Z.ZERO;
    for (int k = 0; k < n - k; ++k) {
      square = square.add(mF.get(k).multiply(mF.get(n - k)));
    }
    square = square.multiply2();
    if ((n & 1) == 0) {
      square = square.add(mF.get(n / 2).square());
    }
    mSquare.add(square);
    Z cube = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      cube = cube.add(mSquare.get(k).multiply(mF.get(n - k)));
    }
    mCube.add(cube);
    return f;
  }
}
