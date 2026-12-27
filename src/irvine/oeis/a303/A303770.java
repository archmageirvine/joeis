package irvine.oeis.a303;

import irvine.oeis.a019.A019565;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A303770 Divisor-or-multiple permutation of squarefree numbers: a(n) = A019565(A303773(n)).
 * @author Gregory Morse
 */
public class A303770 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A303770() {
    super(0, new A303773(), new A019565()::a);
  }
}
