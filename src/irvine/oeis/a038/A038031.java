package irvine.oeis.a038;

import irvine.math.z.Z;

/**
 * A038031
 * @author Gregory Morse
 */
public class A038031 extends A038026 {

  private long mRecord = 0;

  @Override
  protected long select(final long a, final long phimax) {
    // The positions in the data are indexed by A038030, not A038029.
    if (a > mRecord) {
      mRecord = a;
      return super.select(a, phimax);
    }
    return 0;
  }

  @Override
  public Z next() {
    Z t;
    do {
      t = super.next();
    } while (t.isZero());
    return t;
  }
}
