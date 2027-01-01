package irvine.oeis.a116;

import irvine.math.z.Z;
import irvine.oeis.a095.A095163;

/**
 * A116548 a(n) = smallest divisor d of n that occurs earlier in the sequence fewer than a(d) times.
 * @author Gregory Morse
 */
public class A116548 extends A095163 {

  @Override
  protected long allowance(final long n, final Z d) {
    return d.longValue();
  }
}
