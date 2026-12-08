package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276874 Sums-complement of the Beatty sequence for sqrt(8).
 * @author Gregory Morse
 */
public class A276874 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276874() {
    super(CR.valueOf(8).sqrt());
  }
}
