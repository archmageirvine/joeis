package irvine.oeis.a326;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A326764 Lexicographically earliest array T(x,y,z) of nonnegative integers with x, y, z &gt;= 0, such that the terms alongside any line parallel to any of the 13 axes of rotation of a cube are distinct.
 * @author Gregory Morse
 */
public class A326764 extends Sequence0 {

  private final CubeLineTraversal mPoint = new CubeLineTraversal();
  private final List<Map<Long, BitSet>> mLines = new ArrayList<>();
  private final BitSet[] mCurrent = new BitSet[CubeLineTraversal.DIRECTIONS.size()];
  private final BitSet mUsed = new BitSet();

  /** Construct the sequence. */
  public A326764() {
    for (int k = 0; k < mCurrent.length; ++k) {
      mLines.add(new HashMap<>());
    }
  }

  @Override
  public Z next() {
    mPoint.advance();
    mUsed.clear();
    for (int k = 0; k < mCurrent.length; ++k) {
      final long line = CubeLineTraversal.DIRECTIONS.get(k).line(mPoint);
      final BitSet used = mLines.get(k).computeIfAbsent(line, key -> new BitSet());
      mCurrent[k] = used;
      mUsed.or(used);
    }
    final int mex = mUsed.nextClearBit(0);
    for (final BitSet used : mCurrent) {
      used.set(mex);
    }
    return Z.valueOf(mex);
  }
}
