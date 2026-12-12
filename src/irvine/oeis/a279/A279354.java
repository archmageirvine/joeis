package irvine.oeis.a279;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A279354 a(n) = A046523(A279356(n)).
 * @author Gregory Morse
 */
public class A279354 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A279354() {
    super(1, DirectSequence.create(new A046523()), new A279356());
  }
}
