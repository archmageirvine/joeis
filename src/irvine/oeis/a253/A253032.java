package irvine.oeis.a253;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253032
 * @author Gregory Morse
 */
public class A253032 extends ArraySelector {

  /** Construct the sequence. */
  public A253032() {
    super(1, new TripleColorOrbitArray(3, Colors.TWO, Colors.TWO, Colors.ANY, Colors.ANY), 1, n -> new int[] {n, 4});
  }
}
