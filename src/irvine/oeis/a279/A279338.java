package irvine.oeis.a279;

import irvine.oeis.a003.A003961;

/**
 * A279338 a(1) = 1, for n &gt; 1, if A079559(n) = 0, a(n) = 2*a(A256992(n)), otherwise a(n) = A003961(a(A256992(n))).
 * @author Gregory Morse
 */
public class A279338 extends A279336 {

  /** Construct the sequence. */
  public A279338() {
    super(true, new A003961()::a);
  }
}
