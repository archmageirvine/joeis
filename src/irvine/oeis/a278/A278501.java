package irvine.oeis.a278;

import irvine.oeis.a046.A046523;
import irvine.oeis.a279.A279336;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278501 a(n) = A046523(A279336(n)).
 * @author Gregory Morse
 */
public class A278501 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278501() {
    super(1, new A046523(), new A279336());
  }
}
