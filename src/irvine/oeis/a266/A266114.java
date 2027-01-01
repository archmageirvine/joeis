package irvine.oeis.a266;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A266114 Least siblings in A263267-tree: numbers n for which there doesn't exist any k &lt; n such that k - d(k) = n - d(n), where d(n) = A000005(n), the number of divisors of n.
 * @author Gregory Morse
 */
public class A266114 extends Sequence1 {

  private final HashSet<Long> mSeen = new HashSet<>();
  private final boolean mFirst;
  private long mN = 0;

  protected A266114(final boolean first) {
    mFirst = first;
  }

  /** Construct the sequence. */
  public A266114() {
    this(true);
  }

  @Override
  public Z next() {
    while (true) {
      if (mSeen.add(++mN - Functions.SIGMA0.l(mN)) == mFirst) {
        return Z.valueOf(mN);
      }
    }
  }
}
