package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A403212 Number of ordered pairs (p,q) with p, q &gt;= 3 such that the Schl\u00e4fli symbol {p,q} denotes a regular tiling of the hyperbolic plane and p*q &lt;= n.
 * @author Sean A. Irvine
 */
public class A403212 extends AbstractSequence {

  private long mN = 19;

  /** Construct the sequence. */
  public A403212() {
    super(20);
  }

  @Override
  public Z next() {
    ++mN;
    long sum = 0;
    for (long p = 3; p <= mN; ++p) {
      for (long q = 3; p * q <= mN; ++q) {
        if ((p - 2) * (q - 2) > 4) {
          ++sum;
        }
      }
    }
    return Z.valueOf(sum);
  }
}
