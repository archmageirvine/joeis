package irvine.oeis.a356;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A356234 Irregular triangle read by rows where row n is the ordered factorization of n into maximal gapless divisors.
 * @author Gregory Morse
 */
public class A356234 extends Sequence1 {

  private final Queue<Z> mRow = new ArrayDeque<>();
  private long mN = 1;

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      final FactorSequence fs = Jaguar.factor(++mN);
      Z part = Z.ONE;
      long last = 0;
      for (final Z p : fs.toZArray()) {
        final long i = Functions.PRIME_PI.l(p);
        if (last != 0 && i > last + 1) {
          mRow.add(part);
          part = Z.ONE;
        }
        part = part.multiply(p.pow(fs.getExponent(p)));
        last = i;
      }
      mRow.add(part);
    }
    return mRow.remove();
  }
}
