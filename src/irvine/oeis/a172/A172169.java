package irvine.oeis.a172;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A172169 Decimal expansion of solution to x=Fibonacci(x) with 0&lt;x&lt;1.
 * @author Gregory Morse
 */
public class A172169 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A172169() {
    super(0, CR.valueOf(0.25), CR.valueOf(0.375),
      x -> CR.PHI.pow(x).subtract(CR.PI.multiply(x).cos().divide(CR.PHI.pow(x))).subtract(x.multiply(CR.FIVE.sqrt())));
  }
}
