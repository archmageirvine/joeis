package irvine.oeis.a324;

import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324194 A000120-deficiency of n permuted by A163511: a(n) = A192895(A163511(n)).
 * @author Gregory Morse
 */
public class A324194 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324194() {
    super(0, new A163511(), BitCountDeficiency::of);
  }
}
