package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;

/**
 * A204971 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically, diagonally or antidiagonally at least two different ways, and new values 0..1 introduced in row major order.
 * @author Gregory Morse
 */
public class A204971 extends MonochromaticLineArray {

  /** Construct the sequence. */
  public A204971() {
    super(2, true, 2, 8);
  }
}
