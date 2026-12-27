package irvine.oeis.a279;

import irvine.oeis.a064.A064989;

/**
 * A279339 a(1) = 1; for n &gt; 1, if n is even, a(n) = A055938(a(n/2)), otherwise a(n) = A005187(a(A064989(n))).
 * @author Gregory Morse
 */
public class A279339 extends A279337 {

  /** Construct the sequence. */
  public A279339() {
    super(true, new A064989());
  }
}
