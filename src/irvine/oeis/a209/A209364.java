package irvine.oeis.a209;

import irvine.oeis.array.CityBlockRectangles;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209364 Number of nX5 1..3 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209364 extends ArraySelector {

  /** Construct the sequence. */
  public A209364() {
    super(1, new CityBlockRectangles(1, 3), 1, 1, n -> new int[] {n, 5}, true);
  }
}
