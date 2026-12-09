package irvine.oeis.a255;

import irvine.oeis.DiagonalLineSumArray;

/**
 * A255082 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum one and no antidiagonal sum one.
 * @author Gregory Morse
 */
public class A255082 extends DiagonalLineSumArray {

  /** Construct the sequence. */
  public A255082() {
    super(1, 3, 3, 0b1101, 0b1101);
  }
}
