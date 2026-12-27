package irvine.oeis.a306;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidRealSum;

/**
 * A306243 Decimal expansion of Sum_{n&gt;=2} log(n)/n!.
 * @author Gregory Morse
 */
public class A306243 extends RapidRealSum {

  /** Construct the sequence. */
  public A306243() {
    super(0, 2, true, k -> CR.valueOf(k).log().divide(Functions.FACTORIAL.z(k)));
  }
}
