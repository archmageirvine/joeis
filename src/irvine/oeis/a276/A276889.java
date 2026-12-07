package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276889 Sums-complement of the Beatty sequence for sqrt(2) + sqrt(3).
 * @author Gregory Morse
 */
public class A276889 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276889() {
    super(CR.TWO.sqrt().add(CR.valueOf(3).sqrt()));
  }
}
