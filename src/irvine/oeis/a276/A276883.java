package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276883 Sums-complement of the Beatty sequence for 2 + sqrt(3).
 * @author Gregory Morse
 */
public class A276883 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276883() {
    super(CR.TWO.add(CR.valueOf(3).sqrt()));
  }
}
