package irvine.oeis.a100;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A100939 Decimal expansion of the root of x^Pi - x - 1.
 * @author Gregory Morse
 */
public class A100939 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A100939() {
    super(1, CR.ONE, CR.TWO,
      x -> x.pow(CR.PI).subtract(x).subtract(1));
  }
}
