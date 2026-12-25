package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A288229 Coefficients of 1/(Sum_{k&gt;=0} [(k+1)*r]*(-x)^k), where r = Pi/2 and [ ] = floor.
 * @author Gregory Morse
 */
public class A288229 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A288229() {
    super(null, CR.PI.divide(2), true);
  }
}
