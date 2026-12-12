package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252877
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A252877 extends ArraySelector {

  /** Construct the sequence. */
  public A252877() {
    super(1, new TripleColorOrbitArray(3, Colors.TWO_OR_THREE, Colors.ONE_OR_TWO, Colors.TWO, Colors.TWO), 1, n -> new int[] {n, 1});
  }
}
