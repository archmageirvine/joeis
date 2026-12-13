package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252808
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A252808 extends ArraySelector {

  /** Construct the sequence. */
  public A252808() {
    super(1, new TripleColorOrbitArray(5, Colors.ONE_OR_THREE, Colors.ONE_OR_THREE, Colors.TWO, Colors.TWO), 1, n -> new int[] {n, 5});
  }
}
