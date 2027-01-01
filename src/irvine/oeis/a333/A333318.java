package irvine.oeis.a333;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A333318 Decimal expansion of the number x that satisfies x^x = 2x as well as x != 2.
 * @author Gregory Morse
 */
public class A333318 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A333318() {
    super(0, CR.valueOf(0.25), CR.valueOf(0.5),
      x -> x.pow(x).subtract(x.multiply(2)));
  }
}
