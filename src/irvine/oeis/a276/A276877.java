package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276877 Sums-complement of the Beatty sequence for Pi.
 * @author Gregory Morse
 */
public class A276877 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276877() {
    super(CR.PI);
  }
}
