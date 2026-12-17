package irvine.oeis.a256;

import irvine.oeis.LineSumDiagram;

/**
 * A256748 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum 3 and no antidiagonal sum 3 and no row sum 0 and no column sum 0.
 * @author Gregory Morse
 */
public class A256748 extends LineSumDiagram {

  /** Construct the sequence. */
  public A256748() {
    super(2, 0b1110, 0b1110, 0b111, 0b111);
  }
}
