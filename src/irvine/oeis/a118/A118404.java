package irvine.oeis.a118;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A118404 Triangle T, read by rows, where all columns of T are different and yet all columns of the matrix square T^2 (A118407) are equal; also equals the matrix inverse of triangle A118400.
 * T^2 (A118407) are equal; also equals the matrix inverse of triangle A118400.
 * @author Gregory Morse
 */
public class A118404 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A118404() {
    super(0, "1,2,0,1,0,0", "1,1,1,1,0,0,1,1,0,0");
  }
}
