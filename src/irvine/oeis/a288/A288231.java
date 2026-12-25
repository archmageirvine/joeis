package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A288231 Coefficients of 1/(Sum_{k&gt;=0} [(k+1)*r]*(-x)^k), where r = 4^(1/3) and [ ] = floor.
 * @author Gregory Morse
 */
public class A288231 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A288231() {
    super(null, CR.FOUR.pow(new Q(1, 3)), true);
  }
}
