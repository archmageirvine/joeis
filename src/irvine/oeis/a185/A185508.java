package irvine.oeis.a185;

import irvine.oeis.transform.AccumulationArray;

/**
 * A185508 Third accumulation array, T, of the natural number array A000027, by antidiagonals.
 * @author Gregory Morse
 */
public class A185508 extends AccumulationArray {

  /** Construct the sequence. */
  public A185508() {
    super(1, new A185507());
  }
}
