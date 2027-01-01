package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.a154.A154694;
import irvine.oeis.triangle.Triangle;

/**
 * A174673 Triangle read by rows: T(n,m)=A154694(n,m)-A154694(n,0)+1.
 * @author Gregory Morse
 */
public class A174673 extends Triangle {

  private final A154694 mA = new A154694();
  private Z mFirst;

  /** Construct the sequence. */
  public A174673() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final Z term = mA.next();
    if (k == 0) {
      mFirst = term;
    }
    return term.subtract(mFirst).add(1);
  }
}
