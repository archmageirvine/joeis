package irvine.oeis.a290;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000203;
import irvine.oeis.a289.A289626;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A290088 a(n) = A289626(A000203(n)).
 * @author Gregory Morse
 */
public class A290088 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A290088() {
    super(1, DirectSequence.create(1, new A289626()), new A000203());
  }
}
