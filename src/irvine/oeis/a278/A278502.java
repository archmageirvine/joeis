package irvine.oeis.a278;

import irvine.oeis.a046.A046523;
import irvine.oeis.a279.A279338;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278502 a(n) = A046523(A279338(n)).
 * @author Gregory Morse
 */
public class A278502 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278502() {
    super(1, new A046523(), new A279338());
  }
}
