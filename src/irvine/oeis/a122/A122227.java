package irvine.oeis.a122;

import irvine.oeis.DirectSequence;
import irvine.oeis.a057.A057117;
import irvine.oeis.a057.A057548;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A122227 a(n) = A057548(A057117(n)).
 * @author Gregory Morse
 */
public class A122227 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A122227() {
    super(0, DirectSequence.create(new A057548()), new A057117());
  }
}
