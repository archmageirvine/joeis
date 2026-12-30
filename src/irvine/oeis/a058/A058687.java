package irvine.oeis.a058;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a056.A056642;

/**
 * A058687 Number of matroids of rank 3 on n labeled points.
 * @author Gregory Morse
 */
public class A058687 extends AbstractSequence {

  private final A056642 mSpaces = new A056642();
  private final List<Z> mSimple = new ArrayList<>();
  private final int mExtra;

  /**
   * Construct the sequence.
   * @param loops whether loops are allowed
   */
  protected A058687(final boolean loops) {
    super(3);
    mExtra = loops ? 1 : 0;

    mSpaces.next();
    mSpaces.next();
  }

  /** Construct the sequence. */
  public A058687() {
    this(true);
  }

  @Override
  public Z next() {
    // Omit the single-line space. Partition the points into parallel
    // classes; an optional extra point marks the block of loops.
    mSimple.add(mSpaces.next().subtract(1));
    Z sum = Z.ZERO;
    for (int k = 0; k < mSimple.size(); ++k) {
      sum = sum.add(mSimple.get(k).multiply(Functions.STIRLING2.z(mSimple.size() + 2 + mExtra, k + 3 + mExtra)));
    }
    return sum;
  }
}
