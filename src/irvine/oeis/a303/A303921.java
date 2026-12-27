package irvine.oeis.a303;

import irvine.math.z.Z;

/**
 * A303921 Main diagonal of triangle A303920: a(n) = A303920(n,n) for n&gt;=0.
 * @author Gregory Morse
 */
public class A303921 extends A303920 {

  private int mN = 0;

  @Override
  public Z next() {
    // The central entries have flattened indices n*(n+1).
    for (int j = 1; j < 2 * mN; ++j) {
      super.next();
    }
    ++mN;
    return super.next();
  }
}
