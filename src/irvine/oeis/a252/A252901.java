package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252901
 * @author Gregory Morse
 */
public class A252901 extends ArraySelector {

  /** Construct the sequence. */
  public A252901() {
    super(1, new TripleColorOrbitArray(4, Colors.TWO, Colors.TWO, Colors.ANY, Colors.ANY), 1, n -> new int[] {n, 3});
  }
}
