package irvine.oeis.a271;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A271354 Products of two distinct Fibonacci numbers, both greater than 1.
 * @author Gregory Morse
 */
public class A271354 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private int mN = 3;

  @Override
  public Z next() {
    while (mPending.isEmpty() || mPending.first().compareTo(Functions.FIBONACCI.z(mN + 1).multiply2()) >= 0) {
      final Z fn = Functions.FIBONACCI.z(++mN);
      for (int k = 3; k < mN; ++k) {
        mPending.add(fn.multiply(Functions.FIBONACCI.z(k)));
      }
    }
    return mPending.pollFirst();
  }
}
