package irvine.oeis.a105;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A105169 Decimal expansion of ultraradical of Pi: real x such that x^5 + x = Pi.
 * @author Gregory Morse
 */
public class A105169 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A105169() {
    super(1, CR.ZERO, CR.TWO,
      x -> x.pow(5).add(x).subtract(CR.PI));
  }
}
