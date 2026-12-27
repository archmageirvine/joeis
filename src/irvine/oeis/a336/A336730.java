package irvine.oeis.a336;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidRealSum;

/**
 * A336730 Decimal expansion of Sum_{n&gt;=1} log(n)^n / n!.
 * @author Gregory Morse
 */
public class A336730 extends RapidRealSum {

  /** Construct the sequence. */
  public A336730() {
    super(0, 2, true, k -> CR.valueOf(k).log().pow(k).divide(Functions.FACTORIAL.z(k)));
  }
}
