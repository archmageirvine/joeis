package irvine.oeis.a258;

import irvine.oeis.LineSumDiagram;

/**
 * A258966 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum 0 and no antidiagonal sum 3 and no row sum 0 or 3 and no column sum 0 or 3.
 * @author Gregory Morse
 */
public class A258966 extends LineSumDiagram {

  /** Construct the sequence. */
  public A258966() {
    super(2, 0b110, 0b110, 0b1110, 0b111);
  }
}
