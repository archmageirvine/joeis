package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A288230 Coefficients of 1/(Sum_{k&gt;=0} [(k+1)*r]*(-x)^k), where r = sqrt(5/2) and [ ] = floor.
 * @author Gregory Morse
 */
public class A288230 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A288230() {
    super(null, CR.FIVE.divide(2).sqrt(), true);
  }
}
