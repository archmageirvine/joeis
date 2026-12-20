package irvine.oeis.a007;

import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A007448 Knuth's sequence (or Knuth numbers): a(n+1) = 1 + min( 2*a(floor(n/2)), 3*a(floor(n/3)) ).
 * @author Sean A. Irvine
 */
public class A007448 extends Sequence0 implements DirectSequence {

  // Map the last index of each constant run to its value.
  private final TreeMap<Z, Z> mRuns = new TreeMap<>();
  private long mN = -1;

  /** Construct the sequence. */
  public A007448() {
    mRuns.put(Z.ZERO, Z.ONE);
  }

  @Override
  public Z a(final Z n) {
    while (mRuns.lastKey().compareTo(n) < 0) {
      final Z k = mRuns.lastKey();
      final Map.Entry<Z, Z> b = mRuns.ceilingEntry(k.divide2());
      final Map.Entry<Z, Z> c = mRuns.ceilingEntry(k.divide(3));
      final Z x = b.getValue().multiply2();
      final Z y = c.getValue().multiply(3);
      // Both branches increase monotonically. On a tie the longer run wins.
      final Z end2 = b.getKey().add(1).multiply2();
      final Z end3 = c.getKey().add(1).multiply(3);
      final int cmp = x.compareTo(y);
      mRuns.put(cmp < 0 ? end2 : cmp > 0 ? end3 : end2.max(end3), x.min(y).add(1));
    }
    return mRuns.ceilingEntry(n).getValue();
  }

  /**
   * Return the last index in the run containing index n.
   * @param n index
   * @return last index
   */
  public Z endOfRun(final Z n) {
    a(n);
    return mRuns.ceilingKey(n);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
