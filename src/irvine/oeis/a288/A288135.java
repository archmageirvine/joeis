package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A288135 Coefficients of 1/(Sum_{k&gt;=0} [(k+1)*r]*(-x)^k), where r = sqrt(7/3) and [ ] = floor.
 * @author Gregory Morse
 */
public class A288135 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A288135() {
    super(null, CR.SEVEN.divide(3).sqrt(), true);
  }
}
