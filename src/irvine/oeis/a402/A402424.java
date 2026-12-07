package irvine.oeis.a402;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001223;

/**
 * A402424 Smallest k such that the k-th and all later rows of the triangle of iterated absolute differences of the first n prime gaps contain no entries exceeding 2 (the row of the n gaps itself is row 0).
 * @author Sean A. Irvine
 */
public class A402424 extends Sequence1 {

  private final Sequence mGaps;
  private final ArrayList<Long> mA = new ArrayList<>();

  protected A402424(final Sequence diffs) {
    mGaps = diffs;
  }

  /** Construct the sequence. */
  public A402424() {
    this(new A001223());
  }

  private boolean is(final ArrayList<Long> t) {
    for (final long v : t) {
      if (v > 2) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    mA.add(mGaps.next().longValueExact());
    long k = 0;
    ArrayList<Long> t = mA;
    while (!is(t)) {
      final ArrayList<Long> next = new ArrayList<>(t.size() - 1);
      for (int j = 1; j < t.size(); ++j) {
        final long v = Math.abs(t.get(j) - t.get(j - 1));
        next.add(v);
      }
      t = next;
      ++k;
    }
    return Z.valueOf(k);
  }
}
