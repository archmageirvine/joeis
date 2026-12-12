package irvine.oeis.a253;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253029
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A253029 extends ArraySelector {

  /** Construct the sequence. */
  public A253029() {
    super(1, new TripleColorOrbitArray(3, Colors.TWO, Colors.TWO, Colors.ANY, Colors.ANY), 1, n -> new int[] {n, 1});
  }
}
