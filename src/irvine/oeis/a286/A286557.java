package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286557 a(n) = A046523(A286555(n)).
 * @author Gregory Morse
 */
public class A286557 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286557() {
    super(0, DirectSequence.create(new A046523()), new A286555());
  }
}
