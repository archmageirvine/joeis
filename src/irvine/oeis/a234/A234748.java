package irvine.oeis.a234;

import irvine.oeis.a193.A193231;
import irvine.oeis.a235.A235041;
import irvine.oeis.a235.A235042;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234748 Self-inverse and multiplicative permutation of natural numbers, A235041-conjugate of Blue code: a(n) = A235042(A193231(A235041(n))).
 * A235042(A193231(A235041(n))).
 * @author Gregory Morse
 */
public class A234748 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A234748() {
    super(0, new SimpleTransformSequence(0, new A235041(), MemorySequence.cachedSequence(new A193231())::a),
      new A235042()::a);
  }
}
