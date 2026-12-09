package irvine.oeis.a183;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A183594 T(n,k)=1/24 the number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock containing exactly three distinct values.
 * distinct values.
 * @author Gregory Morse
 */
public class A183594 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A183594() {
    super(4, false, 3);
  }
}
