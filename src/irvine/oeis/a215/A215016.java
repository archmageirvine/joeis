package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A215016 Decimal expansion of the product of 1 - 1/2^2^n over all n &gt;= 0.
 * @author Gregory Morse
 */
public class A215016 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A215016() {
    super(0, reciprocals(k -> Z.TWO.pow(Z.TWO.pow(k)), 0, k -> true, 1));
  }
}
