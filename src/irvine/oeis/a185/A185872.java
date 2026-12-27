package irvine.oeis.a185;

import irvine.oeis.transform.AccumulationArray;

/**
 * A185872 Accumulation array of the (odd,odd)-polka dot array A185868, by antidiagonals.
 * @author Gregory Morse
 */
public class A185872 extends AccumulationArray {

  /** Construct the sequence. */
  public A185872() {
    super(1, new A185868());
  }
}
