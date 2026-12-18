package irvine.oeis.a087;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087807 Prime factors of solutions to 24^n == 1 (mod n).
 * @author Sean A. Irvine
 */
public class A087807 extends A000040 {

  private static final Z Z23 = Z.valueOf(23);
  private static final Z Z24 = Z.valueOf(24);
  private final HashSet<Z> mA = new HashSet<>();

  private boolean is(final Z p) {
    if (p.equals(Z23)) {
      return true;
    }
    if (Z24.mod(p).isZero()) {
      return false;
    }
    for (final Z q : Jaguar.factor(Functions.ORDER.z(p, 24)).toZArray()) {
      if (!mA.contains(q)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      if (is(p)) {
        mA.add(p);
        return p;
      }
    }
  }
}
