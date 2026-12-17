package irvine.oeis.a209;

import irvine.oeis.array.CityBlockStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209176 Number of nX4 0..3 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209176 extends ArraySelector {

  /** Construct the sequence. */
  public A209176() {
    super(1, new CityBlockStrip(0, 3), 1, 1, n -> new int[] {n, 4}, true);
  }
}
