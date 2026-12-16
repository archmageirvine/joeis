package irvine.oeis.a268;

import irvine.oeis.FilterSequence;

/**
 * A268679 a(n) = A268389(A001969(1+n)); A268389 without its zero terms.
 * @author Gregory Morse
 */
public class A268679 extends FilterSequence {

  /** Construct the sequence. */
  public A268679() {
    super(1, new A268389(), k -> !k.isZero());
  }
}
