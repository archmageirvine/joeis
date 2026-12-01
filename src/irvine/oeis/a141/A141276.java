package irvine.oeis.a141;

import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.a338.A338038;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A141276 a(n) = A338038(A002808(n)).
 * @author Gregory Morse
 */
public class A141276 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A141276() {
    super(1, DirectSequence.create(new A338038()), new A002808());
  }
}
