package irvine.oeis.a185;

import irvine.oeis.transform.AccumulationArray;

/**
 * A185507 Second accumulation array, T, of the natural number array A000027, by antidiagonals.
 * @author Gregory Morse
 */
public class A185507 extends AccumulationArray {

  /** Construct the sequence. */
  public A185507() {
    super(1, new A185506());
  }
}
