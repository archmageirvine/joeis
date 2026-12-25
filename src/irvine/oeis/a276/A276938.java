package irvine.oeis.a276;

import irvine.oeis.a003.A003961;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A276938 Second row of A276941: a(n) = A003961(A276937(n)).
 * @author Gregory Morse
 */
public class A276938 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A276938() {
    super(1, new A276937(), new A003961()::a);
  }
}
