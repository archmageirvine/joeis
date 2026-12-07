package irvine.oeis.a278;

import irvine.oeis.a046.A046523;
import irvine.oeis.a246.A246378;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278527 a(n) = A046523(A246378(n)).
 * @author Gregory Morse
 */
public class A278527 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278527() {
    super(1, new A046523(), new A246378());
  }
}
