package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087939 Prime hypotenuse of primitive Pythagorean triangles with nonprime odd short leg.
 * @author Sean A. Irvine
 */
public class A087939 extends Sequence1 {

  private long mC = 4;
  private long mB = 4;

  protected Z select(final long a, final long b, final long c) {
    return Z.valueOf(c);
  }

  @Override
  public Z next() {
    while (true) {
      if (++mB >= mC) {
        mC = Functions.NEXT_PRIME.l(mC);
        mB = 1;
      }
      if (Functions.GCD.l(mC, mB) == 1) {
        final long a2 = mC * mC - mB * mB;
        final long a = Functions.SQRT.l(a2);
        if ((a & 1) == 1 && a < mB && a * a == a2 && Functions.GCD.l(a, mC) == 1 && Functions.GCD.l(a, mB) == 1 && !Predicates.PRIME.is(a)) {
          return select(a, mB, mC);
        }
      }
    }
  }
}
