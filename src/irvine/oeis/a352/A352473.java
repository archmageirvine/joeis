package irvine.oeis.a352;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidRealSum;

/**
 * A352473 Decimal expansion of Sum_{k&gt;=2} (log(k!) / k!).
 * @author Gregory Morse
 */
public class A352473 extends RapidRealSum {

  /** Construct the sequence. */
  public A352473() {
    super(0, 2, true, k -> CR.valueOf(Functions.FACTORIAL.z(k)).log().divide(Functions.FACTORIAL.z(k)));
  }
}
