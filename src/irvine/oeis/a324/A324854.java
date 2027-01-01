package irvine.oeis.a324;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A324854 Lexicographically earliest sequence containing 1 and all positive integers &gt; 2 whose prime indices already belong to the sequence.
 * @author Gregory Morse
 */
public class A324854 extends Sequence1 {

  private final Set<Long> mSeen = new HashSet<>();
  private final boolean mSquareFree;
  private long mN = 2;

  /**
   * Construct the sequence.
   * @param squareFree start with 2 and require squarefree terms, otherwise start with 1
   */
  protected A324854(final boolean squareFree) {
    mSquareFree = squareFree;
  }

  /** Construct the sequence. */
  public A324854() {
    this(false);
  }

  private boolean accept(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      if ((mSquareFree && fs.getExponent(p) > 1) || !mSeen.contains(Functions.PRIME_PI.l(p))) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    if (mSeen.isEmpty()) {
      final long start = mSquareFree ? 2 : 1;
      mSeen.add(start);
      return Z.valueOf(start);
    }
    while (!accept(++mN)) {
      // Search
    }
    mSeen.add(mN);
    return Z.valueOf(mN);
  }
}
