package irvine.oeis.a105;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A105171 Ultraradical of e. Decimal expansion of the real x such that x^5 + x = e.
 * @author Gregory Morse
 */
public class A105171 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A105171() {
    super(1, CR.ZERO, CR.TWO,
      x -> x.pow(5).add(x).subtract(CR.E));
  }
}
