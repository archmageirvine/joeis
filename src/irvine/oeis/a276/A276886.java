package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276886 Sums-complement of the Beatty sequence for 2 + phi.
 * @author Gregory Morse
 */
public class A276886 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276886() {
    super(CR.TWO.add(CR.PHI));
  }
}
