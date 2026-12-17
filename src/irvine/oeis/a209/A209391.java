package irvine.oeis.a209;

import irvine.oeis.array.CityBlockMatches;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209391 Number of nX2 1..4 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209391 extends ArraySelector {

  /** Construct the sequence. */
  public A209391() {
    super(1, new CityBlockMatches(1, 4), 1, 1, n -> new int[] {n, 2}, true);
  }
}
