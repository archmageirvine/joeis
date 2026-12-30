package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.a266.A266411;
import irvine.util.array.DynamicIntArray;

/**
 * A101267 a(1) = 1; a(n) = a(2^ceiling(log_2(n)) + 1 - n)th smallest positive integer not yet in the sequence.
 * @author Gregory Morse
 */
public class A101267 extends A266411 {

  private final DynamicIntArray mA = new DynamicIntArray();
  private int mN = 0;

  protected int term(final int n) {
    return mA.get(n);
  }

  @Override
  protected int rank(final int n) {
    return n == 1 ? 1 : term(2 * Integer.highestOneBit(n - 1) + 1 - n);
  }

  @Override
  public Z next() {
    final Z t = super.next();
    mA.set(++mN, t.intValueExact());
    return t;
  }
}
