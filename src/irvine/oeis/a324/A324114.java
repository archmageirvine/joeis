package irvine.oeis.a324;

import irvine.oeis.a005.A005940;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324114 A000120-deficiency of n permuted by Doudna-sequence: a(n) = A192895(A005940(1+n)).
 * @author Gregory Morse
 */
public class A324114 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324114() {
    super(0, new A005940(), BitCountDeficiency::of);
  }
}
