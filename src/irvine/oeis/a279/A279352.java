package irvine.oeis.a279;

import irvine.oeis.a122.A122111;
import irvine.oeis.a249.A249818;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A279352 Permutation of natural numbers: a(n) = A122111(A249818(n)).
 * @author Gregory Morse
 */
public class A279352 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A279352() {
    super(new A249818(), new A122111()::a);
  }
}
