package irvine.oeis.a251;

import irvine.oeis.LineSumDiagram;

/**
 * A251829 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and column sum not 3 or 6 and every diagonal and antidiagonal sum 3 or 6.
 * @author Gregory Morse
 */
public class A251829 extends LineSumDiagram {

  /** Construct the sequence. */
  public A251829() {
    super(4, 0b1110110111, 0b1110110111, 0b1001000, 0b1001000);
  }
}
