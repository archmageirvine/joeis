package irvine.oeis.a305;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A305274 Decimal expansion of x such that x^(x+3) = x^x + x^3.
 * @author Gregory Morse
 */
public class A305274 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A305274() {
    super(1, CR.ONE, CR.TWO,
      x -> x.pow(x).multiply(x.pow(3).subtract(1)).subtract(x.pow(3)));
  }
}
