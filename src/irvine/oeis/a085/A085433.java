package irvine.oeis.a085;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A085433 Resultant of the polynomial x^3-1 and the Chebyshev polynomial of the second kind U_n(x).
 * @author Sean A. Irvine
 */
public class A085433 extends Sequence1 {

  // At conjugate primitive cube roots the product satisfies the recurrence
  // with characteristic polynomial t^4 - 4t^3 - 6t^2 - 4t + 1.
  private final LinearRecurrence mNorm = new LinearRecurrence(1, new long[] {-1, 4, 6, 4}, new long[] {4, 21, 112, 589});
  private long mN = 1;

  @Override
  public Z next() {
    return mNorm.next().multiply(++mN);
  }
}
