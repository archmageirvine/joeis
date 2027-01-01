package irvine.oeis.a165;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidRealSum;

/**
 * A165733 Decimal expansion of Sum_{n&gt;=1} (e^(1/n!) - 1).
 * @author Gregory Morse
 */
public class A165733 extends RapidRealSum {

  /** Construct the sequence. */
  public A165733() {
    super(1, 1, true,
      k -> CR.ONE.divide(Functions.FACTORIAL.z(k)).exp().subtract(1));
  }
}
