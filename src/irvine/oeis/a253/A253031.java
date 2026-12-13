package irvine.oeis.a253;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253031
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A253031 extends ArraySelector {

  /** Construct the sequence. */
  public A253031() {
    super(1, new TripleColorOrbitArray(3, Colors.TWO, Colors.TWO, Colors.ANY, Colors.ANY), 1, n -> new int[] {n, 3});
  }
}
