package irvine.oeis.a252;

import irvine.oeis.LineSumDiagram;

/**
 * A252544 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and diagonal sum equal to 1 3 4 6 or 7 and every 3X3 column and antidiagonal sum not equal to 1 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252544 extends LineSumDiagram {

  /** Construct the sequence. */
  public A252544() {
    super(4, 0b11011010, 0b1100100101, 0b11011010, 0b1100100101);
  }
}
