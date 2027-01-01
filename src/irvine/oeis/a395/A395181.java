package irvine.oeis.a395;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007434;

/**
 * A395181 Values taken by Jordan's totient function J_2, A007434.
 * @author Gregory Morse
 */
public class A395181 extends Sequence1 {

  private final TreeSet<Z> mValues = new TreeSet<>();
  private final A007434 mJordan = new A007434();
  private Z mN = Z.ONE;

  @Override
  public Z next() {
    // J_2(n) >= n^2 / zeta(2) > n^2 / 2.
    while (mValues.isEmpty() || mN.square().compareTo(mValues.first().multiply2()) <= 0) {
      mValues.add(mJordan.next());
      mN = mN.add(1);
    }
    return mValues.pollFirst();
  }
}
