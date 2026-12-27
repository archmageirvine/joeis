package irvine.oeis.a279;

import irvine.oeis.a268.A268674;

/**
 * A279349 a(1) = 1, for n &gt; 1, if n is even, a(n) = A055938(a(n/2)), otherwise a(n) = A005187(a(A268674(n))).
 * @author Gregory Morse
 */
public class A279349 extends A279337 {

  /** Construct the sequence. */
  public A279349() {
    super(true, new A268674());
  }
}
