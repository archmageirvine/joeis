package irvine.oeis.a372;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A372446 a(n) = A372358(A372443(n)).
 * @author Gregory Morse
 */
public class A372446 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A372446() {
    super(0, new A372443(), new A372358()::a);
  }
}
