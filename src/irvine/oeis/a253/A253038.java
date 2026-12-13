package irvine.oeis.a253;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253038
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A253038 extends ArraySelector {

  /** Construct the sequence. */
  public A253038() {
    super(1, new TripleColorOrbitArray(4, Colors.TWO, Colors.TWO, Colors.TWO, Colors.TWO), 1, n -> new int[] {n, 2});
  }
}
