package irvine.oeis.a253;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253021
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A253021 extends ArraySelector {

  /** Construct the sequence. */
  public A253021() {
    super(1, new TripleColorOrbitArray(4, Colors.ONE_OR_THREE, Colors.ONE_OR_THREE, Colors.TWO, Colors.TWO), 1, n -> new int[] {n, 4});
  }
}
