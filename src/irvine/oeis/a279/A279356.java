package irvine.oeis.a279;

import irvine.oeis.a241.A241909;
import irvine.oeis.a249.A249818;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A279356 Permutation of natural numbers: a(n) = A241909(A249818(n)).
 * @author Gregory Morse
 */
public class A279356 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A279356() {
    super(new A249818(), new A241909()::a);
  }
}
