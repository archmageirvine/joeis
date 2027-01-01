package irvine.oeis.a366;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A366565 Decimal expansion of the smaller real solution to x*2^(1/x) = e.
 * @author Gregory Morse
 */
public class A366565 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A366565() {
    super(0, CR.valueOf(0.25), CR.valueOf(0.5),
      x -> x.multiply(CR.TWO.pow(x.inverse())).subtract(CR.E));
  }
}
