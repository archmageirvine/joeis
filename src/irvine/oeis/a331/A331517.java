package irvine.oeis.a331;

import java.util.ArrayList;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000166;
import irvine.oeis.a008.A008284;

/**
 * A331517 a(n) = Sum_{k=0..n} p(n,k) * !k, where p(n,k) = number of partitions of n into k parts and !k = subfactorial of k.
 * @author Gregory Morse
 */
public class A331517 extends Sequence0 {

  private final A008284 mPartitions = new A008284();
  private final A000166 mDerangements = new A000166();
  private final ArrayList<Z> mValues = new ArrayList<>();
  private int mN = -1;

  @Override
  public Z next() {
    mValues.add(mDerangements.next());
    return ++mN == 0 ? Z.ONE : Integers.SINGLETON.sum(1, mN, k -> mPartitions.a(mN, k).multiply(mValues.get(k.intValue())));
  }
}
