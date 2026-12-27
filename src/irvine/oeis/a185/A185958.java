package irvine.oeis.a185;

import irvine.oeis.a051.A051125;
import irvine.oeis.transform.AccumulationArray;

/**
 * A185958 Accumulation array of the array max{n,k}, by antidiagonals.
 * @author Gregory Morse
 */
public class A185958 extends AccumulationArray {

  /** Construct the sequence. */
  public A185958() {
    super(1, new A051125());
  }
}
