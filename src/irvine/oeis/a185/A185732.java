package irvine.oeis.a185;

import irvine.oeis.a086.A086270;
import irvine.oeis.transform.AccumulationArray;

/**
 * A185732 Accumulation array of the polygonal number array (A086270), by antidiagonals.
 * @author Gregory Morse
 */
public class A185732 extends AccumulationArray {

  /** Construct the sequence. */
  public A185732() {
    super(1, new A086270());
  }
}
