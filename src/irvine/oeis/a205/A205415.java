package irvine.oeis.a205;

import irvine.oeis.MonochromaticLineArray;

/**
 * A205415 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically or nw-to-se diagonally exactly two ways, and new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A205415 extends MonochromaticLineArray {

  /** Construct the sequence. */
  public A205415() {
    super(3, false, 2, 2);
  }
}
