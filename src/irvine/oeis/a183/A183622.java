package irvine.oeis.a183;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A183622 T(n,k)=1/120 the number of (n+1)X(k+1) 0..4 arrays with every 2X2 subblock containing four distinct values.
 * values.
 * @author Gregory Morse
 */
public class A183622 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A183622() {
    super(5, false, 4);
  }
}
