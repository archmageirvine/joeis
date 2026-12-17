package irvine.oeis.a209;

import irvine.oeis.array.CityBlockSubsets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209719 Number of nX3 0..4 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209719 extends ArraySelector {

  /** Construct the sequence. */
  public A209719() {
    super(1, new CityBlockSubsets(0, 4), 1, 1, n -> new int[] {n, 3}, true);
  }
}
