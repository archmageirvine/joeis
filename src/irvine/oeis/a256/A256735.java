package irvine.oeis.a256;

import irvine.oeis.DiagonalLineSumArray;

/**
 * A256735 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum zero and no antidiagonal sum three.
 * @author Gregory Morse
 */
public class A256735 extends DiagonalLineSumArray {

  /** Construct the sequence. */
  public A256735() {
    super(1, 3, 3, 0b1110, 0b111);
  }
}
