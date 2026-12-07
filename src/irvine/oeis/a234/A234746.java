package irvine.oeis.a234;

import irvine.oeis.a091.A091246;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A234746 Self-inverse permutation of integers induced by the restriction of blue-code to reducible polynomials over GF(2): a(n) = A091246(A193231(A091242(n))).
 * over GF(2): a(n) = A091246(A193231(A091242(n))).
 * @author Gregory Morse
 */
public class A234746 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A234746() {
    super(1, new A091246(), new A234745());
  }
}
