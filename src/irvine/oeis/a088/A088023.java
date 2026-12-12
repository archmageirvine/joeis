package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A088023 Set a(1) = 1. Then take the list of defined initial terms, reverse their order, add 1, 2, 3, ... to the reversed list in succession and append this new list to the right of the previously defined terms. Repeat this process indefinitely.
 * @author Gregory Morse
 */
public class A088023 extends Sequence1 implements DirectSequence {

  private Z mN = Z.ZERO;

  @Override
  public Z a(final Z n) {
    Z k = n;
    Z total = Z.ONE;
    while (k.compareTo(Z.ONE) > 0) {
      final Z block = Z.ONE.shiftLeft(k.subtract(1).bitLength() - 1);
      total = total.add(k.subtract(block));
      k = block.multiply2().subtract(k).add(1);
    }
    return total;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
