package irvine.oeis.a185;

import irvine.oeis.a000.A000027;
import irvine.oeis.transform.AccumulationArray;

/**
 * A185506 Accumulation array, T, of the natural number array A000027, by antidiagonals.
 * @author Gregory Morse
 */
public class A185506 extends AccumulationArray {

  /** Construct the sequence. */
  public A185506() {
    super(1, new A000027());
  }
}
