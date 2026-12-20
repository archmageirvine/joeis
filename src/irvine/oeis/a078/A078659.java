package irvine.oeis.a078;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A078659 Expansion of 1/Product_{ n &gt;= 2, n not of the form 2^k-1 } (1+x^n).
 * @author Sean A. Irvine
 */
public class A078659 extends EulerTransform {

  /** Construct the sequence. */
  public A078659() {
    super(0, 1);
  }

  private int allowed(final int k) {
    return Predicates.POWER_OF_TWO.is(k + 1L) ? 0 : 1;
  }

  @Override
  protected Z advance() {
    // 1/(1+x^k) = (1-x^k)/(1-x^(2k)).
    return Z.valueOf(((mN & 1) == 0 ? allowed(mN / 2) : 0) - allowed(mN));
  }
}
