package irvine.oeis.a209;

import irvine.oeis.array.CityBlockRectangles;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209392 Number of nX3 1..4 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209392 extends ArraySelector {

  /** Construct the sequence. */
  public A209392() {
    super(1, new CityBlockRectangles(1, 4), 1, 1, n -> new int[] {n, 3}, true);
  }
}
