package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a355.A355702;

/**
 * A363162 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not yet appeared that has the same number of distinct prime divisors as a(n-2) + a(n-1).
 * @author Gregory Morse
 */
public class A363162 extends A355702 {

  @Override
  protected long count(final Z n) {
    return Functions.OMEGA.l(n);
  }
}
