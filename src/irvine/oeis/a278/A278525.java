package irvine.oeis.a278;

import irvine.oeis.a046.A046523;
import irvine.oeis.a241.A241916;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278525 Filtering sequence (related to prime factorization): a(n) = A046523(A241916(n)).
 * @author Gregory Morse
 */
public class A278525 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278525() {
    super(1, new A046523(), new A241916());
  }
}
