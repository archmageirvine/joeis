package irvine.oeis.a279;

import irvine.oeis.InverseSequence;

/**
 * A279344 a(0) = 1, a(2n) = A005187(a(n)), a(2n+1) = A055938(a(n)).
 * @author Gregory Morse
 */
public class A279344 extends InverseSequence {

  /** Construct the sequence. */
  public A279344() {
    super(0, 0, new A279343(), 1);
  }
}
