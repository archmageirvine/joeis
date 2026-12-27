package irvine.oeis.a292;

import irvine.oeis.a285.A285712;

/**
 * A292591 a(1) = 0, a(2) = 1; and for n &gt; 2, a(n) = 2*a(A285712(n)) + [1 == (n mod 3)].
 * @author Gregory Morse
 */
public class A292591 extends A292590 {

  /** Construct the sequence. */
  public A292591() {
    super(1, new A285712());
  }
}
