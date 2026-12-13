package irvine.oeis.a253;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253043
 * @author Gregory Morse
 */
public class A253043 extends ArraySelector {

  /** Construct the sequence. */
  public A253043() {
    super(1, new TripleColorOrbitArray(4, Colors.TWO, Colors.TWO, Colors.TWO, Colors.TWO), 1, n -> new int[] {n, 7});
  }
}
