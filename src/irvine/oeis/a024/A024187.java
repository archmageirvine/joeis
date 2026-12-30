package irvine.oeis.a024;

import irvine.oeis.a001.A001711;

/**
 * A024187 n-th elementary symmetric function of 3,4,...,n+3.
 * @author Gregory Morse
 */
public class A024187 extends A001711 {

  /** Construct the sequence. */
  public A024187() {
    setOffset(1);
    super.next(); // [x] Product_{k=3..n+3} (x+k), starting at n = 1.
  }
}
