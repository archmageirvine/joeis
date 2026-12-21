package irvine.oeis.a332;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.tree.PolygonalCactusSequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A332648 Array read by antidiagonals: T(n,k) is the number of rooted unlabeled k-gonal cacti having n polygons.
 * @author Gregory Morse
 */
public class A332648 extends UpperLeftTriangle {

  private final Map<Integer, DirectSequence> mColumns = new HashMap<>();
  private final boolean mRooted;
  private final boolean mLimited;

  protected A332648(final boolean rooted, final boolean limited) {
    super(0, 0, 1, -1);
    mRooted = rooted;
    mLimited = limited;
  }

  /** Construct the sequence. */
  public A332648() {
    this(true, false);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mColumns.computeIfAbsent(k, j -> DirectSequence.create(new PolygonalCactusSequence(0, j, mRooted, mLimited))).a(n);
  }
}
