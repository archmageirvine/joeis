package irvine.oeis.a185;

import irvine.oeis.transform.AccumulationArray;

/**
 * A185876 Fourth accumulation array of A051340, by antidiagonals.
 * @author Gregory Morse
 */
public class A185876 extends AccumulationArray {

  /** Construct the sequence. */
  public A185876() {
    super(1, new A185875());
  }
}
