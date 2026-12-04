package irvine.oeis.a245;

import irvine.oeis.a057.A057889;
import irvine.oeis.a235.A235041;
import irvine.oeis.a235.A235042;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A245453 Self-inverse and multiplicative permutation of natural numbers, A235041-conjugate of balanced bit-reverse: a(n) = A235042(A057889(A235041(n))).
 * reverse: a(n) = A235042(A057889(A235041(n))).
 * @author Gregory Morse
 */
public class A245453 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A245453() {
    super(0, new SimpleTransformSequence(0, new A235041(), new A057889()::a),
      new A235042()::a);
  }
}
