package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252990
 * @author Gregory Morse
 */
public class A252990 extends ArraySelector {

  /** Construct the sequence. */
  public A252990() {
    super(1, new TripleColorOrbitArray(3, Colors.TWO, Colors.TWO, Colors.ONE_OR_TWO, Colors.TWO_OR_THREE), 1, n -> new int[] {n, 4});
  }
}
