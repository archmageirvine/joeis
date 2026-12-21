package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A306770 Decimal expansion of Sum_{k&gt;=0} 1/(k! + (k+1)! + (k+2)!).
 * @author Gregory Morse
 */
public class A306770 extends RapidRationalSum {

  /** Construct the sequence. */
  public A306770() {
    super(0, 0, 1, k -> new Q(1, Functions.FACTORIAL.z(k).multiply((k + 2L) * (k + 2))));
  }
}
