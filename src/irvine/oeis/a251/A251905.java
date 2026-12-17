package irvine.oeis.a251;

import irvine.oeis.LineSumDiagram;

/**
 * A251905 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and column sum unequal to 4 or 5 and every diagonal and antidiagonal sum equal to 4 or 5.
 * @author Gregory Morse
 */
public class A251905 extends LineSumDiagram {

  /** Construct the sequence. */
  public A251905() {
    super(4, 0b1111001111, 0b1111001111, 0b110000, 0b110000);
  }
}
