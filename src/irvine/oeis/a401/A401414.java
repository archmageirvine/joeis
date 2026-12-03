package irvine.oeis.a401;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A401414 allocated for Vincenzo Librandi.
 * @author Sean A. Irvine
 */
public class A401414 extends A000040 {

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final Z p = super.next();
      if (Predicates.SQUARE.is(p.add(3))) {
        return Z.valueOf(mN);
      }
    }
  }
}

