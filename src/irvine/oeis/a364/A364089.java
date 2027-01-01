package irvine.oeis.a364;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A364089 a(n) is the greatest k such that the base-n digits of 2^k are all distinct.
 * @author Gregory Morse
 */
public class A364089 extends Sequence2 {

  private int mN = 1;

  @Override
  public Z next() {
    ++mN;
    int k = Z.valueOf(mN).pow(mN).bitLength();
    while (!Predicates.DISTINCT_DIGITS.is(mN, Z.ONE.shiftLeft(--k))) {
      // At most mN digits can be distinct.
    }
    return Z.valueOf(k);
  }
}
