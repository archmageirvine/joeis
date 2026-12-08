package irvine.oeis.a279;

import irvine.oeis.InversionSequenceMaxima;

/**
 * A279544 Number of length n inversion sequences avoiding the patterns 000, 010, 100, 110, 120, and 210.
 * @author Gregory Morse
 */
public class A279544 extends InversionSequenceMaxima {

  /** Construct the sequence. */
  public A279544() {
    super(Bounds.WEAK_WEAK);
  }
}
