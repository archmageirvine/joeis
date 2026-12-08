package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276881 Sums-complement of the Beatty sequence for 1 + sqrt(5).
 * @author Gregory Morse
 */
public class A276881 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276881() {
    super(CR.ONE.add(CR.FIVE.sqrt()));
  }
}
