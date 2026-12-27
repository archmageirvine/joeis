package irvine.oeis.a185;

import irvine.oeis.transform.AccumulationArray;

/**
 * A185734 Third accumulation array of the polygonal number array (A086270), by antidiagonals.
 * @author Gregory Morse
 */
public class A185734 extends AccumulationArray {

  /** Construct the sequence. */
  public A185734() {
    super(1, new A185733());
  }
}
