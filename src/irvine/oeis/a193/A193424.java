package irvine.oeis.a193;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidRealSum;

/**
 * A193424 Decimal expansion of Sum_{n&gt;=1} log(n+1)/n!.
 * @author Gregory Morse
 */
public class A193424 extends RapidRealSum {

  /** Construct the sequence. */
  public A193424() {
    super(1, 1, true,
      k -> CR.valueOf(k + 1).log().divide(Functions.FACTORIAL.z(k)));
  }
}
