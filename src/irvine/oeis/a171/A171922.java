package irvine.oeis.a171;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicIntArray;

/**
 * A171922 For definition see Comments lines.
 * @author Gregory Morse
 */
public class A171922 extends Sequence1 {

  // Greedy construction of A171922, conditions (6) and (7); see also
  // Hugo van der Sanden's program linked from the entry.
  private final DynamicIntArray mA = new DynamicIntArray();
  private final BitSet mUsed = new BitSet();
  private final BitSet mReserved = new BitSet();
  private final List<int[]> mGuards = new ArrayList<>();
  private int mN = 0;

  // If a(i - 1) is still unknown, (7) forbids the chain starting at
  // i - 2, stepping by a(j) at j, from ever reaching i + a(i) - 1.
  private boolean check(final List<int[]> guards) {
    for (final int[] guard : mGuards) {
      int j = guard[0];
      while (j < guard[1] && mA.get(j) != 0) {
        j += mA.get(j);
      }
      if (j == guard[1]) {
        return false;
      }
      if (j < guard[1]) {
        guards.add(new int[] {j, guard[1]});
      }
    }
    return true;
  }

  private boolean accept(final int value) {
    if (mReserved.get(mN + 1 + value)) {
      return false;
    }
    final List<int[]> work = new ArrayList<>();
    final int oldSize = mGuards.size();
    work.add(new int[] {mN, value});
    int k = 0;
    while (k < work.size()) {
      final int i = work.get(k)[0];
      final int v = work.get(k)[1];
      final int target = i + 1 + v;
      // By (6), the link from i + 1 must have a unique target.
      if (mA.get(i) != 0 || mReserved.get(target)) {
        break;
      }
      mA.set(i, v);
      mReserved.set(target);
      ++k;
      if (mA.get(i - 1) != 0) {
        work.add(new int[] {i + mA.get(i - 1), v});
      } else if (i > 2) {
        mGuards.add(new int[] {i - 2, target - 2});
      }
      if (mA.get(i + 1) != 0) {
        work.add(new int[] {target, mA.get(i + 1)});
      }
    }
    final List<int[]> guards = new ArrayList<>();
    if (k == work.size() && check(guards)) {
      mGuards.clear();
      mGuards.addAll(guards);
      return true;
    }
    // Undo exactly the assignments made by this trial.
    mGuards.subList(oldSize, mGuards.size()).clear();
    while (--k >= 0) {
      final int i = work.get(k)[0];
      mReserved.clear(i + 1 + mA.get(i));
      mA.set(i, 0);
    }
    return false;
  }

  @Override
  public Z next() {
    if (mA.get(++mN) == 0) {
      int v = mUsed.nextClearBit(1);
      while (!accept(v)) {
        v = mUsed.nextClearBit(v + 1);
      }
      mUsed.set(v);
    }
    return Z.valueOf(mA.get(mN));
  }
}
