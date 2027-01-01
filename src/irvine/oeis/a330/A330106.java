package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.a320.A320322;

/**
 * A330106 Number of integer partitions of n whose product is a powerful number.
 * @author Gregory Morse
 */
public class A330106 extends A320322 {

  /** Construct the sequence. */
  public A330106() {
    super(false, Z.ZERO);
  }

  @Override
  protected boolean accept(final int[] powers) {
    boolean nonempty = false;
    for (final int e : powers) {
      if (e == 1) {
        return false;
      }
      nonempty |= e > 0;
    }
    return nonempty;
  }
}
