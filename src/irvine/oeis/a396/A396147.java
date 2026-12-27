package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidRealSum;

/**
 * A396147 Decimal expansion of Sum_{k&gt;0} log(2^k/(2^k-1))/2^k.
 * @author Gregory Morse
 */
public class A396147 extends RapidRealSum {

  /** Construct the sequence. */
  public A396147() {
    super(0, 1, false, k -> CR.ONE.subtract(CR.ONE.shiftRight(k)).log().negate().shiftRight(k));
  }
}
