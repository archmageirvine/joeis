package irvine.oeis.a209;

import irvine.oeis.array.CityBlockStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209468 Number of n X n 0..2 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209468 extends ArraySelector {

  /** Construct the sequence. */
  public A209468() {
    super(1, new CityBlockStrip(0, 2), 1, 1, n -> new int[] {n, n}, true);
  }
}
