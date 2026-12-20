package irvine.oeis.a078;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A078657 Expansion of 1/Product_{ n &gt;= 2, n not of the form 2^k-1 } (1 - x^n).
 * @author Sean A. Irvine
 */
public class A078657 extends EulerTransform {

  /** Construct the sequence. */
  public A078657() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    return Predicates.POWER_OF_TWO.is(mN + 1L) ? Z.ZERO : Z.ONE;
  }
}
