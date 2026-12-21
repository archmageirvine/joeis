package irvine.oeis.a283;

import irvine.oeis.a046.A046523;
import irvine.oeis.a243.A243103;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A283990 a(n) = A046523(A243103(n)).
 * @author Gregory Morse
 */
public class A283990 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A283990() {
    super(1, new A046523(), new A243103());
  }
}
