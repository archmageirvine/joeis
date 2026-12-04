package irvine.oeis.a234;

import irvine.oeis.a014.A014580;
import irvine.oeis.memory.SequenceOrdinals;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234751 Self-inverse permutation of integers induced by the restriction of blue-code to irreducible polynomials over GF(2): a(n) = A091227(A193231(A014580(n))).
 * over GF(2): a(n) = A091227(A193231(A014580(n))).
 * @author Gregory Morse
 */
public class A234751 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A234751() {
    super(1, new A234750(),
      new SequenceOrdinals(new A014580())::count);
  }
}
