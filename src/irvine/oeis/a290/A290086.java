package irvine.oeis.a290;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000010;
import irvine.oeis.a289.A289626;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A290086 a(n) = A289626(A000010(n)).
 * @author Gregory Morse
 */
public class A290086 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A290086() {
    super(1, DirectSequence.create(1, new A289626()), new A000010());
  }
}
