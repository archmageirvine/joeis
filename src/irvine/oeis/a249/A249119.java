package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A249119 Decimal expansion of Product_{k &gt;= 0} 1+1/(2^(2^k)+1).
 * @author Gregory Morse
 */
public class A249119 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A249119() {
    super(1, reciprocals(k -> Z.TWO.pow(Z.TWO.pow(k)).add(1), 0, k -> false, 2));
  }
}
