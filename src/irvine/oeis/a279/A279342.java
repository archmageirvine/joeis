package irvine.oeis.a279;

import irvine.oeis.InverseSequence;

/**
 * A279342 a(0) = 1, a(1) = 2, a(2n) = A055938(a(n)), a(2n+1) = A005187(a(n)).
 * @author Gregory Morse
 */
public class A279342 extends InverseSequence {

  /** Construct the sequence. */
  public A279342() {
    super(0, 0, new A279341(), 1);
  }
}
