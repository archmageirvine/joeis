package irvine.oeis.a253;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253039
 * @author Gregory Morse
 */
public class A253039 extends ArraySelector {

  /** Construct the sequence. */
  public A253039() {
    super(1, new TripleColorOrbitArray(4, Colors.TWO, Colors.TWO, Colors.TWO, Colors.TWO), 1, n -> new int[] {n, 3});
  }
}
