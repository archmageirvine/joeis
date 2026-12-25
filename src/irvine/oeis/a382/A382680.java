package irvine.oeis.a382;

import irvine.oeis.DirectSequence;
import irvine.oeis.a380.A380817;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A382680 a(n) = A382499(A380817(n)).
 * @author Gregory Morse
 */
public class A382680 extends DirectTransformSequence {
  /** Construct the sequence. */
  public A382680() {
    super(1, DirectSequence.create(new A380817()), new A382499());
  }
}
