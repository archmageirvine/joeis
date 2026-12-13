package irvine.oeis.a143;

import java.util.ArrayDeque;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a270.A270562;

/**
 * A143417 Irregular triangle in which row n gives the k such that the reduced totient function psi(k) = A002174(n).
 * @author Gregory Morse
 */
public class A143417 extends Sequence1 {
  private final A270562 mLargest = new A270562();
  private final ArrayDeque<Z> mRow = new ArrayDeque<>();
  private Z mExponent = Z.ZERO;

  @Override
  public Z next() {
    while (mRow.isEmpty()) {
      final Z max = mLargest.next();
      mExponent = mExponent.add(1);
      if (!max.isZero()) {
        for (final Z d : Jaguar.factor(max).divisorsSorted()) {
          if (Functions.CARMICHAEL_LAMBDA.z(d).equals(mExponent)) {
            mRow.add(d);
          }
        }
      }
    }
    return mRow.removeFirst();
  }
}
