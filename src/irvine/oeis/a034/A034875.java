package irvine.oeis.a034;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A034875 Smallest integer not the sum of powers of some earlier terms.
 * @author Sean A. Irvine
 */
public class A034875 extends CachedSequence {

  /** Construct the sequence. */
  public A034875() {
    super(1);
  }

  private boolean is(final Z n, final int index) {
    if (n.isZero()) {
      return true;
    }
    if (index < 1) {
      return false;
    }
    Z t = Z.ONE;
    final Z v = a(index);
    while (t.compareTo(n) <= 0) {
      if (is(n.subtract(t), index - 1)) {
        return true;
      }
      if (index == 1) {
        break; // i.e. v == 1
      }
      t = t.multiply(v);
    }
    return is(n, index - 1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    Z m = a(n - 1);
    while (true) {
      m = m.add(1);
      if (!is(m, n - 1)) {
        return m;
      }
    }
  }
}
