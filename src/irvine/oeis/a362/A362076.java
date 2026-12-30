package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.base.GreedyDigitAvoidance;

/**
 * A362076 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the least positive integer not occurring earlier such that a(n) shares no digit with a(n-2) * a(n-1).
 * @author Gregory Morse
 */
public class A362076 extends GreedyDigitAvoidance {

  @Override
  protected int forbidden(final int n, final Z older, final Z last) {
    return n <= 2 ? 0 : Functions.SYNDROME.i(older.multiply(last));
  }
}
