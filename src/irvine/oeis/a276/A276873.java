package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276873 Sums-complement of the Beatty sequence for sqrt(7).
 * @author Gregory Morse
 */
public class A276873 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276873() {
    super(CR.valueOf(7).sqrt());
  }
}
