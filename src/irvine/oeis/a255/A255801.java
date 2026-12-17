package irvine.oeis.a255;

import irvine.oeis.LineSumDiagram;

/**
 * A255801 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum 1 and no antidiagonal sum 2 and no row sum 0 and no column sum 3.
 * @author Gregory Morse
 */
public class A255801 extends LineSumDiagram {

  /** Construct the sequence. */
  public A255801() {
    super(2, 0b1110, 0b111, 0b1101, 0b1011);
  }
}
