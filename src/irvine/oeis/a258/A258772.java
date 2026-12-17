package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006370;

/**
 * A258772 Number of fixed points in the Collatz (3x+1) trajectory of n.
 * @author Gregory Morse
 */
public class A258772 extends Sequence1 implements DirectSequence {

  private final DirectSequence mMap;
  private final int mStart;
  private long mN = 0;

  protected A258772(final DirectSequence map, final int start) {
    mMap = map;
    mStart = start;
  }

  /** Construct the sequence. */
  public A258772() {
    this(new A006370(), 1);
  }

  @Override
  public Z a(final Z n) {
    if (n.signum() <= 0) {
      throw new IllegalArgumentException();
    }
    long count = 0;
    long k = mStart;
    Z t = n;
    while (true) {
      if (t.equals(Z.valueOf(k))) {
        ++count;
      }
      if (Z.ONE.equals(t)) {
        return Z.valueOf(count);
      }
      t = mMap.a(t);
      ++k;
    }
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
