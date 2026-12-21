package irvine.oeis.a279;

import irvine.oeis.a046.A046523;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A279350 a(n) = A046523(A279352(n)).
 * @author Gregory Morse
 */
public class A279350 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A279350() {
    super(1, new A046523(), new A279352());
  }
}
