package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252949
 * @author Gregory Morse
 */
public class A252949 extends ArraySelector {

  /** Construct the sequence. */
  public A252949() {
    super(1, new TripleColorOrbitArray(3, Colors.TWO, Colors.TWO, Colors.TWO, Colors.ANY), 1, n -> new int[] {n, 5});
  }
}
