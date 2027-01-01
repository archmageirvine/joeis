package irvine.oeis.a320;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A320881 Numbers equal to a prime plus its digit sum.
 * @author Gregory Morse
 */
public class A320881 extends A000040 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private Z mP = Z.ZERO;

  @Override
  public Z next() {
    // All unseen images exceed the last prime processed.
    while (mPending.isEmpty() || mPending.first().compareTo(mP) > 0) {
      mP = super.next();
      mPending.add(mP.add(Functions.DIGIT_SUM.z(mP)));
    }
    return mPending.pollFirst();
  }
}
