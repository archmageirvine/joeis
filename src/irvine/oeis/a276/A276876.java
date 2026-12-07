package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276876 Sums-complement of the Beatty sequence for 2e.
 * @author Gregory Morse
 */
public class A276876 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276876() {
    super(CR.TWO.multiply(CR.E));
  }
}
