package irvine.oeis.a185;

import irvine.oeis.transform.AccumulationArray;

/**
 * A185880 Second accumulation array of A185877, by antidiagonals.
 * @author Gregory Morse
 */
public class A185880 extends AccumulationArray {

  /** Construct the sequence. */
  public A185880() {
    super(1, new A185878());
  }
}
