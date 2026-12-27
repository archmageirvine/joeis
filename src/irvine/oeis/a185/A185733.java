package irvine.oeis.a185;

import irvine.oeis.transform.AccumulationArray;

/**
 * A185733 Second accumulation array of the polygonal number array (A086270), by antidiagonals.
 * @author Gregory Morse
 */
public class A185733 extends AccumulationArray {

  /** Construct the sequence. */
  public A185733() {
    super(1, new A185732());
  }
}
