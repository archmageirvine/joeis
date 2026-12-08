package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276871 Sums-complement of the Beatty sequence for sqrt(5).
 * @author Gregory Morse
 */
public class A276871 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276871() {
    super(CR.FIVE.sqrt());
  }
}
