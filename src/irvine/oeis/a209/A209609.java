package irvine.oeis.a209;

import irvine.oeis.array.CityBlockStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209609 Number of nX7 1..2 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209609 extends ArraySelector {

  /** Construct the sequence. */
  public A209609() {
    super(1, new CityBlockStrip(1, 2), 1, 1, n -> new int[] {n, 7}, true);
  }
}
