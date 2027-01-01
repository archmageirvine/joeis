package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.a006.A006218;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A346172 Decimal expansion of Sum_{k&gt;=1} 1/(k! * 2^A006218(k)).
 * @author Gregory Morse
 */
public class A346172 extends RapidRationalSum {

  private static final A006218 DIVISOR_SUM = new A006218();

  /** Construct the sequence. */
  public A346172() {
    super(0, 1, 2,
      k -> new Q(1, Functions.FACTORIAL.z(k).shiftLeft(DIVISOR_SUM.a(k).intValueExact())));
  }
}
