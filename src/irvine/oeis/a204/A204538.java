package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;

/**
 * A204538 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically or nw-to-se diagonally exactly two ways, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A204538 extends MonochromaticLineArray {

  /** Construct the sequence. */
  public A204538() {
    super(4, false, 2, 2);
  }
}
