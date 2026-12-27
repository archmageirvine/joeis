package irvine.oeis.a304;

import irvine.oeis.a019.A019565;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304537 Suspected divisor-or-multiple permutation of squarefree numbers: a(n) = A019565(A304533(n)).
 * @author Gregory Morse
 */
public class A304537 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A304537() {
    super(0, new A304533(), new A019565()::a);
  }
}
