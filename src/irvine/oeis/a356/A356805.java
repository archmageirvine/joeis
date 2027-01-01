package irvine.oeis.a356;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A356805 Decimal expansion of the unique positive real root of the equation x^x^(x - 1) = x + 1.
 * @author Gregory Morse
 */
public class A356805 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A356805() {
    super(1, CR.valueOf(1.75), CR.TWO,
      x -> x.pow(x.pow(x.subtract(1))).subtract(x).subtract(1));
  }
}
