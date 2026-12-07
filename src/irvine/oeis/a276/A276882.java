package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276882 Sums-complement of the Beatty sequence for 2 + sqrt(2).
 * @author Gregory Morse
 */
public class A276882 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276882() {
    super(CR.TWO.add(CR.TWO.sqrt()));
  }
}
