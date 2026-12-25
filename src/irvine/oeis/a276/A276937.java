package irvine.oeis.a276;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A276937 Numbers m with at least one prime factor prime(k) such that prime(k)^k is a divisor of m, but with no factor prime(j) such that prime(j)^(j+1) divides m.
 * @author Gregory Morse
 */
public class A276937 extends Sequence1 {

  private Z mN = Z.ONE;

  private static boolean is(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    boolean equal = false;
    for (final Z p : fs.toZArray()) {
      final int c = Functions.PRIME.z(fs.getExponent(p)).compareTo(p);
      if (c > 0) {
        return false;
      }
      equal |= c == 0;
    }
    return equal;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (!is(mN));
    return mN;
  }
}
