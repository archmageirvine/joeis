package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402357 Number of strongly connected digraphs on n unlabeled nodes such that for every node h, every strongly connected component of D - h receives exactly one edge from outside.
 * @author Gregory Morse
 */
public class A402357 extends Sequence1 {

  private final List<Z> mRooted = new ArrayList<>();
  private final List<Z> mLists = new ArrayList<>();
  private final List<Z> mExponent = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();

  {
    mRooted.add(Z.ONE);
    mLists.add(Z.ONE);
    mExponent.add(Z.ZERO);
    mLog.add(Z.ZERO);
  }

  @Override
  public Z next() {
    final int n = mRooted.size();
    // B = x*Rooted. Form 1/(1-B) and x*B'/(1-B) for lists and cycles.
    Z lists = Z.ZERO;
    Z log = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final Z t = mRooted.get(k - 1).multiply(mLists.get(n - k));
      lists = lists.add(t);
      log = log.add(t.multiply(k));
    }
    mLists.add(lists);
    mLog.add(log);
    // Rooted directed cacti are multisets of nonempty lists of rooted cacti.
    mExponent.add(Integers.SINGLETON.sumdiv(n, d -> mLists.get(d.intValue()).multiply(d)));
    Z rooted = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      rooted = rooted.add(mExponent.get(k).multiply(mRooted.get(n - k)));
    }
    mRooted.add(rooted.divide(n));
    // Cycle-rooted objects minus those with a marked incidence.
    final Z cycles = Integers.SINGLETON.sumdiv(n, d -> mLog.get(d.intValue()).multiply(Functions.PHI.z(n / d))).divide(n);
    return cycles.subtract(lists).add(mRooted.get(n - 1));
  }
}
