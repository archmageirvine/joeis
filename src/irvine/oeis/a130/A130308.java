package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006882;

/**
 * A130308 Primes of the form [k!! - (k-1)!! + (k-2)!! - ... 1!!] - 1.
 * @author Georg Fischer
 */
public class A130308 extends Sequence1 {

  private final Sequence mDoubleFactorials = new A006882().skip();
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      mSum = mDoubleFactorials.next().subtract(mSum);
      final Z candidate = mSum.subtract(1);
      if (candidate.isProbablePrime()) {
        return candidate;
      }
    }
  }
}
