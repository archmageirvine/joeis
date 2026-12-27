package irvine.oeis.a342;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRealSum;

/**
 * A342201 Decimal expansion of Sum_{k&gt;=1} (1 - (1/k)^(1/k^k)).
 * @author Gregory Morse
 */
public class A342201 extends RapidRealSum {

  /** Construct the sequence. */
  public A342201() {
    super(0, 2, true, k -> CR.ONE.subtract(CR.valueOf(k).log().negate().divide(Z.valueOf(k).pow(k)).exp()));
  }
}
