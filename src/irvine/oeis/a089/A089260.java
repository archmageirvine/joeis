package irvine.oeis.a089;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A089260 Decimal expansion of -x, the largest negative real root of the equation Fibonacci(x) = 0.
 * @author Gregory Morse
 */
public class A089260 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A089260() {
    super(0, CR.valueOf(0.125), CR.valueOf(0.25),
      x -> CR.PHI.pow(x.multiply(-2)).subtract(CR.PI.multiply(x).cos()));
  }
}
