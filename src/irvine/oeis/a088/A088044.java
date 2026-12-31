package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a077.A077564;

/**
 * A088044 Number of partitions of n with distinct prime signatures.
 * @author Sean A. Irvine
 */
public class A088044 extends Sequence1 {

  private final Sequence mA = new A077564().skip();

  @Override
  public Z next() {
    return mA.next();
  }
}
