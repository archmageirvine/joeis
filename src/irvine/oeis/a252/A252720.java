package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252720
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A252720 extends ArraySelector {

  /** Construct the sequence. */
  public A252720() {
    super(1, new TripleColorOrbitArray(4, Colors.TWO, Colors.ONE_OR_THREE, Colors.TWO, Colors.ONE_OR_THREE), 1, n -> new int[] {1, n});
  }
}
