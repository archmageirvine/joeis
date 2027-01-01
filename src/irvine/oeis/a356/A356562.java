package irvine.oeis.a356;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A356562 Decimal expansion of the unique positive real root of the equation x^x^x = x^x + 1.
 * @author Gregory Morse
 */
public class A356562 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A356562() {
    super(1, CR.valueOf(1.5), CR.TWO,
      x -> x.pow(x.pow(x)).subtract(x.pow(x)).subtract(1));
  }
}
