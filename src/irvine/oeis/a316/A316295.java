package irvine.oeis.a316;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A316295 Decimal expansion of x such that x^(x+2) = x^x + x^2.
 * @author Gregory Morse
 */
public class A316295 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A316295() {
    super(1, CR.ONE, CR.TWO,
      x -> x.pow(x).multiply(x.pow(2).subtract(1)).subtract(x.pow(2)));
  }
}
