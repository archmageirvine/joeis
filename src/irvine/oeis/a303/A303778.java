package irvine.oeis.a303;

import irvine.oeis.a019.A019565;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A303778 Divisor-or-multiple permutation of squarefree numbers: a(n) = A019565(A303775(n)).
 * @author Gregory Morse
 */
public class A303778 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A303778() {
    super(0, new A303775(), new A019565()::a);
  }
}
