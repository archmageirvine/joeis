package irvine.oeis.a279;

import irvine.oeis.InversionSequenceMaxima;

/**
 * A279573 Number of length n inversion sequences avoiding the patterns 120 and 210.
 * @author Gregory Morse
 */
public class A279573 extends InversionSequenceMaxima {

  /** Construct the sequence. */
  public A279573() {
    super(Bounds.DISTINCT);
  }
}
