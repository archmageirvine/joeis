package irvine.oeis.a394;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000688;
import irvine.oeis.a380.A380578;

/**
 * A394390 Number of nonisomorphic abelian groups of order n which do not appear as the group of units of the ring Z/kZ taken over every k such that phi(k) = n.
 * @author Gregory Morse
 */
public class A394390 extends Sequence1 {

  private final A380578 mRealized = new A380578();
  private final A000688 mAll = new A000688();

  @Override
  public Z next() {
    return mAll.next().subtract(mRealized.next());
  }
}
