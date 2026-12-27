package irvine.oeis.a304;

import irvine.oeis.a019.A019565;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304087 Divisor-or-multiple permutation of squarefree numbers: a(n) = A019565(A304083(n)).
 * @author Gregory Morse
 */
public class A304087 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A304087() {
    super(0, new A304083(), new A019565()::a);
  }
}
