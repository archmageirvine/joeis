package irvine.oeis.a185;

import irvine.oeis.a007.A007318;
import irvine.oeis.transform.AccumulationArray;

/**
 * A185779 Third accumulation array of Pascal's triangle (as a rectangle), by antidiagonals.
 * @author Gregory Morse
 */
public class A185779 extends AccumulationArray {

  /** Construct the sequence. */
  public A185779() {
    super(1, new AccumulationArray(1, new AccumulationArray(1, new A007318())));
  }
}
