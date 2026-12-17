package irvine.oeis.a209;

import irvine.oeis.array.CityBlockMatches;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209216 Number of nX1 0..7 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209216 extends ArraySelector {

  /** Construct the sequence. */
  public A209216() {
    super(1, new CityBlockMatches(0, 7), 1, 1, n -> new int[] {n, 1}, true);
  }
}
