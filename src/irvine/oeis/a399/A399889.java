package irvine.oeis.a399;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000166;
import irvine.oeis.a062.A062298;

/**
 * A399889 Number of permutations of {1..n} whose fixed points are exactly the prime numbers.
 * @author Sean A. Irvine
 */
public class A399889 extends Sequence0 {

  private final Sequence mA = new A062298().prepend(0);
  private final DirectSequence mB = new A000166();

  @Override
  public Z next() {
    return mB.a(mA.next());
  }
}
