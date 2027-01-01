package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A290321 Sum modulo n of all units u in Z/nZ such that Phi(3,u) is a unit, where Phi is the cyclotomic polynomial.
 * @author Gregory Morse
 */
public class A290321 extends Sequence2 {

  private final int mOrder;
  private long mN = 1;

  protected A290321(final int order) {
    mOrder = order;
  }

  /** Construct the sequence. */
  public A290321() {
    this(3);
  }

  @Override
  public Z next() {
    ++mN;
    long sum = 0;
    for (long u = 1; u < mN; ++u) {
      if (Functions.GCD.l(u, mN) == 1) {
        long v = 1;
        for (int k = 1; k < mOrder; ++k) {
          v = (Math.multiplyExact(v, u) + 1) % mN;
        }
        if (Functions.GCD.l(v, mN) == 1) {
          sum = (sum + u) % mN;
        }
      }
    }
    return Z.valueOf(sum);
  }
}
