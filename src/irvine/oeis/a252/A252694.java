package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252694
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A252694 extends ArraySelector {

  /** Construct the sequence. */
  public A252694() {
    super(1, new TripleColorOrbitArray(4, Colors.TWO, Colors.TWO, Colors.ONE_OR_THREE, Colors.ONE_OR_THREE), 1, n -> new int[] {n, 7});
  }
}
