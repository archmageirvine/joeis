package irvine.oeis.a403;

import irvine.math.MemoryFunctionInt2;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403293 a(n) is the number of moves required in the Tower of Hanoi puzzle with 3 pegs to transfer n disks with disks initially placed as described in the Comments and finishing with all disks on the first peg.
 * @author Sean A. Irvine
 */
public class A403293 extends Sequence1 {

  private int mN = 0;
  private final MemoryFunctionInt2<Z> mB = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int p) {
      if (n == 0) {
        return Z.ZERO;
      }
      final int destination = Predicates.PRIME.is(n) ? 0 : 1 + (n & 1);
      if (destination == p) {
        return get(n - 1, p);
      }
      return Z.ONE.shiftLeft(n - 1).add(get(n - 1, (long) (3 - p - destination)));
    }
  };

  @Override
  public Z next() {
    return mB.get(++mN, 0);
  }
}
