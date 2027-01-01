package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A167992 Least n-digit emirp (A006567) with emirp digital sum, or 0 if no such value.
 * @author Gregory Morse
 */
public class A167992 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final Z min = Z.TEN.pow(mN++);
    final Z limit = min.multiply(10);
    for (Z p = Functions.NEXT_PRIME.z(min); p.compareTo(limit) < 0; p = Functions.NEXT_PRIME.z(p)) {
      if (Predicates.EMIRP.is(Functions.DIGIT_SUM.z(p)) && Predicates.EMIRP.is(p)) {
        return p;
      }
    }
    return Z.ZERO;
  }
}
