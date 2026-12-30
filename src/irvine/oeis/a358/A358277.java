package irvine.oeis.a358;

import irvine.oeis.a356.A356850;

/**
 * A358277 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number not occurring earlier such that a(n) is coprime to the previous Omega(a(n-1)) terms.
 * @author Gregory Morse
 */
public class A358277 extends A356850 {

  /** Construct the sequence. */
  public A358277() {
    super(false, true);
  }
}
