package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a363.A363994;

/**
 * A364612 a(n) = number of partitions of n whose difference multiset has at least one duplicate; see Comments.
 * @author Gregory Morse
 */
public class A364612 extends Sequence0 {

  private final A363994 mA = new A363994();
  private int mN = -1;

  @Override
  public Z next() {
    return Functions.PARTITIONS.z(++mN).subtract(mA.next());
  }
}
