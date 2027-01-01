package irvine.oeis.a248;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidRealSum;

/**
 * A248761 Decimal expansion of sum_{n &gt;= 1} 1/sqrt(n!).
 * @author Gregory Morse
 */
public class A248761 extends RapidRealSum {

  /** Construct the sequence. */
  public A248761() {
    super(1, 1, true,
      k -> CR.valueOf(Functions.FACTORIAL.z(k)).sqrt().inverse());
  }
}
