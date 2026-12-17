package irvine.oeis.a252;

import irvine.oeis.LineSumDiagram;

/**
 * A252334 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and column sum equal to 0 3 5 6 or 8 and every 3X3 diagonal and antidiagonal sum not equal to 0 3 5 6 or 8.
 * @author Gregory Morse
 */
public class A252334 extends LineSumDiagram {

  /** Construct the sequence. */
  public A252334() {
    super(4, 0b101101001, 0b101101001, 0b1010010110, 0b1010010110);
  }
}
