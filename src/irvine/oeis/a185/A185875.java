package irvine.oeis.a185;

import irvine.oeis.transform.AccumulationArray;

/**
 * A185875 Third accumulation array of A051340, by antidiagonals.
 * @author Gregory Morse
 */
public class A185875 extends AccumulationArray {

  /** Construct the sequence. */
  public A185875() {
    super(1, new A185874());
  }
}
