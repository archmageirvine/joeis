package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySumsComplement;

/**
 * A276888 Sums-complement of the Beatty sequence for 2 + sqrt(1/2).
 * @author Gregory Morse
 */
public class A276888 extends BeattySumsComplement {

  /** Construct the sequence. */
  public A276888() {
    super(CR.TWO.add(CR.ONE.divide(CR.TWO).sqrt()));
  }
}
