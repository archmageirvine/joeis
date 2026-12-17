package irvine.oeis.a252;

import irvine.oeis.LineSumDiagram;

/**
 * A252228 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with every 3X3 subblock row and column sum 2 3 or 4 and every diagonal and antidiagonal sum not 2 3 or 4.
 * @author Gregory Morse
 */
public class A252228 extends LineSumDiagram {

  /** Construct the sequence. */
  public A252228() {
    super(3, 0b11100, 0b11100, 0b1100011, 0b1100011);
  }
}
