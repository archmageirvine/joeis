package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A357237 Number of compositions (ordered partitions) of n into distinct parts of the form 2^j - 1.
 * @author Gregory Morse
 */
public class A357237 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    Z rest = mN;
    long previous = Long.MAX_VALUE;
    long length = 0;
    // The part 2^j - 1 exceeds the sum of all smaller allowed parts.
    // Thus the greedy representation is forced if a set exists.
    while (!rest.isZero()) {
      final long j = rest.add(1).bitLength() - 1;
      if (j >= previous) {
        return Z.ZERO;
      }
      rest = rest.subtract(Z.ONE.shiftLeft(j).subtract(1));
      previous = j;
      ++length;
    }
    return Functions.FACTORIAL.z(length);
  }
}
