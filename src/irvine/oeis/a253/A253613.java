package irvine.oeis.a253;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253613
 * @author Gregory Morse
 */
public class A253613 extends ArraySelector {

  /** Construct the sequence. */
  public A253613() {
    super(1, new TripleColorOrbitArray(3, Colors.ONE_OR_TWO, Colors.TWO_OR_THREE, Colors.ONE_OR_TWO, Colors.TWO_OR_THREE), 1, n -> new int[] {n, 3});
  }
}
