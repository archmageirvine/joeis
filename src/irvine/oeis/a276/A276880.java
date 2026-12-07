package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276880 Sums-complement of the Beatty sequence for 1 + sqrt(3).
 * @author Gregory Morse
 */
public class A276880 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276880() {
    super(CR.ONE.add(CR.valueOf(3).sqrt()));
  }
}
