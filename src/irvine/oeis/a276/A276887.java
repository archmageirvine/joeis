package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276887 Sums-complement of the Beatty sequence for 3 + tau.
 * @author Gregory Morse
 */
public class A276887 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276887() {
    super(CR.valueOf(3).add(CR.PHI));
  }
}
