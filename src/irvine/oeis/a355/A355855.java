package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A355855 A family of triangles T(m), m &gt; 0, read by triangles and then by rows; triangle T(1) is [1; 1, 1]; for m &gt; 0, triangle T(m+1) is obtained by replacing each subtriangle [t; u, v] in T(m) by [t; t+u, t+v; u, u+v, v].
 * @author Gregory Morse
 */
public class A355855 extends AbstractSequence {
  private final int mScale;
  private final int mNear;
  private final int mFar;
  private Z[][] mTriangle = {{Z.ONE}, {Z.ONE, Z.ONE}};
  private int mRow = 0;
  private int mColumn = -1;

  /** Construct the sequence. */
  public A355855() {
    this(1, 2, 1, 1);
  }

  /**
   * Choose the subdivision scale and the two edge weights.
   * @param offset sequence offset
   * @param scale subdivision factor (2 or 3)
   * @param near weight of the nearer end of an edge
   * @param far weight of the farther end of an edge
   */
  protected A355855(final int offset, final int scale, final int near, final int far) {
    super(offset);
    mScale = scale;
    mNear = near;
    mFar = far;
  }

  private Z vertex(final int x, final int y) {
    return mTriangle[x + y][y];
  }

  private Z edge(final Z from, final Z to, final int distance) {
    return distance == 1 ? from.multiply(mNear).add(to.multiply(mFar))
      : from.multiply(mFar).add(to.multiply(mNear));
  }

  private Z interpolate(final int x, final int y) {
    final int i = x / mScale;
    final int j = y / mScale;
    final int a = x % mScale;
    final int b = y % mScale;
    if (a == 0) {
      return b == 0 ? vertex(i, j) : edge(vertex(i, j), vertex(i, j + 1), b);
    }
    if (b == 0) {
      return edge(vertex(i, j), vertex(i + 1, j), a);
    }
    if (a + b == mScale) {
      return edge(vertex(i + 1, j), vertex(i, j + 1), b);
    }
    // At scale 3, each old face contributes one interior vertex.
    final Z apex = a + b < mScale ? vertex(i, j) : vertex(i + 1, j + 1);
    return apex.add(vertex(i + 1, j)).add(vertex(i, j + 1));
  }

  private void subdivide() {
    final Z[][] triangle = new Z[(mTriangle.length - 1) * mScale + 1][];
    for (int r = 0; r < triangle.length; ++r) {
      triangle[r] = new Z[r + 1];
      for (int k = 0; k <= r; ++k) {
        triangle[r][k] = interpolate(r - k, k);
      }
    }
    mTriangle = triangle;
  }

  @Override
  public Z next() {
    if (++mColumn > mRow) {
      mColumn = 0;
      if (++mRow == mTriangle.length) {
        subdivide();
        mRow = 0;
      }
    }
    return mTriangle[mRow][mColumn];
  }
}
