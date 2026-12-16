package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;

/**
 * A204289 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically, diagonally or antidiagonally exactly two different ways, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A204289 extends MonochromaticLineArray {

  /** Construct the sequence. */
  public A204289() {
    super(4, true, 2, 2);
  }
}
