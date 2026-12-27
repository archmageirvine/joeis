package irvine.oeis.a007;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000085;

/**
 * A007002 Sum of degrees of irreducible representations of alternating group A_n.
 * @author Gregory Morse
 */
public class A007002 extends Sequence1 {

  private final A000085 mInvolutions = new A000085();
  private int mN = 0;

  @Override
  public Z next() {
    // Conjugate partitions give the same restriction. A self-conjugate
    // partition splits into two constituents whose degrees sum to its degree.
    Z sum = mInvolutions.a(++mN);
    final IntegerPartition part = new IntegerPartition(mN);
    int[] p;
    while ((p = part.next()) != null) {
      if (p[0] == p.length && Arrays.equals(p, IntegerPartition.dual(p))) {
        sum = sum.add(IntegerPartition.numStandardYoungTableaux(p));
      }
    }
    return sum.divide2();
  }
}
