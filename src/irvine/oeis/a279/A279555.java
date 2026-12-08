package irvine.oeis.a279;

import irvine.oeis.InversionSequenceMaxima;

/**
 * A279555 Number of length n inversion sequences avoiding the patterns 110, 210, 120, and 010.
 * @author Gregory Morse
 */
public class A279555 extends InversionSequenceMaxima {

  /** Construct the sequence. */
  public A279555() {
    super(Bounds.WEAK_STRICT);
  }
}
