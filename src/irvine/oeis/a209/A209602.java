package irvine.oeis.a209;

import irvine.oeis.array.CityBlockMatches;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209602 Number of n X n 1..2 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209602 extends ArraySelector {

  /** Construct the sequence. */
  public A209602() {
    super(1, new CityBlockMatches(1, 2), 1, 1, n -> new int[] {n, n}, true);
  }
}
