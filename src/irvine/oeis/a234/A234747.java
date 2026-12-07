package irvine.oeis.a234;

import irvine.oeis.a091.A091202;
import irvine.oeis.a091.A091203;
import irvine.oeis.a193.A193231;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234747 Self-inverse and multiplicative permutation of natural numbers, A091202-conjugate of Blue code: a(n) = A091203(A193231(A091202(n))).
 * A091203(A193231(A091202(n))).
 * @author Gregory Morse
 */
public class A234747 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A234747() {
    super(0, new SimpleTransformSequence(0, new A091202(), MemorySequence.cachedSequence(new A193231())::a),
      new A091203()::a);
  }
}
