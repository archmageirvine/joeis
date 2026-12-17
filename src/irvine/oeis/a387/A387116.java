package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PrimeIndexChoices;
import irvine.oeis.Sequence1;

/**
 * A387116 Number of ways to choose a constant sequence of integer partitions, one of each prime index of n.
 * @author Gregory Morse
 */
public class A387116 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    final int[] p = PrimeIndexChoices.indices(++mN);
    return p.length == 0 ? Z.ONE : p[0] == p[p.length - 1] ? Functions.PARTITIONS.z(p[0]) : Z.ZERO;
  }
}
