package irvine.oeis.a165;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A165561 Primes that are the sum of an integer n and its arithmetic derivative.
 * @author Gregory Morse
 */
public class A165561 extends Sequence1 {

  private final TreeSet<Z> mValues = new TreeSet<>();
  private long mN = 0;

  @Override
  public Z next() {
    while (mValues.isEmpty() || mValues.first().compareTo(Z.valueOf(mN)) > 0) {
      final Z value = Functions.ARD.z(++mN).add(mN);
      if (value.isProbablePrime()) {
        mValues.add(value);
      }
    }
    return mValues.pollFirst();
  }
}
