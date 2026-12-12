package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252841
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A252841 extends ArraySelector {

  /** Construct the sequence. */
  public A252841() {
    super(1, new TripleColorOrbitArray(4, Colors.ONE_OR_TWO, Colors.TWO_OR_THREE, Colors.ONE_OR_TWO, Colors.TWO_OR_THREE), 1, n -> new int[] {n, 1});
  }
}
