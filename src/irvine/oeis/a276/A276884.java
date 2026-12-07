package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276884 Sums-complement of the Beatty sequence for 2 + sqrt(5).
 * @author Gregory Morse
 */
public class A276884 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276884() {
    super(CR.TWO.add(CR.FIVE.sqrt()));
  }
}
