package irvine.oeis.a119;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002034;
import irvine.oeis.a027.A027423;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/**
 * A119628 Inverse permutation to sequence A083872.
 * @author Gregory Morse
 */
public class A119628 extends Sequence1 {

  private final A002034 mMinimum = new A002034();
  private final A027423 mCounts = new A027423();
  private final ArrayList<Z> mDivisors = new ArrayList<>();
  private int mN;

  /** Construct the sequence. */
  public A119628() {
    mDivisors.add(mCounts.next());
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    final int k = mMinimum.a(mN).intValueExact();
    while (mDivisors.size() < k) {
      mDivisors.add(mCounts.next());
    }
    final Z earlier = mDivisors.get(k - 1);
    if (k == mN) {
      return earlier.add(1);
    }
    final Z factorial = Functions.FACTORIAL.z(k);
    final Z previous = factorial.divide(k);
    final Set<Integer> first = new HashSet<>();
    for (final Z p : Jaguar.factor(k).toZArray()) {
      final int prime = p.intValueExact();
      int threshold = prime;
      while (threshold <= mN && previous.mod(threshold) == 0) {
        if (threshold > mN / prime) {
          threshold = 0;
          break;
        }
        threshold *= prime;
      }
      if (threshold > 0) {
        for (long j = threshold; j <= mN; j += threshold) {
          if (factorial.mod(j) == 0) {
            first.add((int) j);
          }
        }
      }
    }
    return earlier.add(first.size());
  }
}
