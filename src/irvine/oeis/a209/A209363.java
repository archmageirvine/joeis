package irvine.oeis.a209;

import irvine.oeis.array.CityBlockStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209363 Number of nX4 1..3 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209363 extends ArraySelector {

  /** Construct the sequence. */
  public A209363() {
    super(1, new CityBlockStrip(1, 3), 1, 1, n -> new int[] {n, 4}, true);
  }
}
