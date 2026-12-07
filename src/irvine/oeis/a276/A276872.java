package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276872 Sums-complement of the Beatty sequence for sqrt(6).
 * @author Gregory Morse
 */
public class A276872 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276872() {
    super(CR.valueOf(6).sqrt());
  }
}
