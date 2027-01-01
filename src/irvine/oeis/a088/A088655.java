package irvine.oeis.a088;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;

/**
 * A088655 a(n) is the absolute value of floor(x^n), where x = e/(2-e) = -3.784422... is derived from e=A001113.
 * @author Gregory Morse
 */
public class A088655 extends LambdaSequence {

  /** Construct the sequence. */
  public A088655() {
    super(1, n -> CR.E.divide(CR.TWO.subtract(CR.E)).pow(n.longValue()).floor().abs());
  }
}
