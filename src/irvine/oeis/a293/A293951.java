package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a181.A181937;

/**
 * A293951 Number of linear extensions of a poset whose Hasse diagram consists of n binary shrubs with type B_n joins.
 * @author Gregory Morse
 */
public class A293951 extends Sequence0 {

  private final A181937 mAndre = new A181937();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mAndre.get(3, 3 * mN + 2);
  }
}
