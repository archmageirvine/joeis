package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a040.A040115;

/**
 * A087599 Smallest nonzero n-digit term of A087597, or 0 if no such number exists.
 * @author Sean A. Irvine
 */
public class A087599 extends Sequence1 {

  private static final DirectSequence A040115 = new A040115();
  private Z mA = null;

  @Override
  public Z next() {
    mA = mA == null ? Z.ONE : mA.multiply(10);
    final Z lim = mA.multiply(10);
    Z ti = Functions.TRINV.z(mA);
    while (true) {
      final Z t = Functions.TRIANGULAR.z(ti);
      if (t.compareTo(lim) >= 0) {
        return null; // there is no solution
      }
      if (t.compareTo(mA) >= 0 && Predicates.TRIANGULAR.is(A040115.a(t))) {
        return t;
      }
      ti = ti.add(1);
    }
  }
}
