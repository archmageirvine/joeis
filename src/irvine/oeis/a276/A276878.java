package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276878 Sums-complement of the Beatty sequence for 2*Pi.
 * @author Gregory Morse
 */
public class A276878 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276878() {
    super(CR.TWO.multiply(CR.PI));
  }
}
