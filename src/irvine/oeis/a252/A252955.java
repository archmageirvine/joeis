package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252955
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A252955 extends ArraySelector {

  /** Construct the sequence. */
  public A252955() {
    super(1, new TripleColorOrbitArray(5, Colors.TWO, Colors.ONE_OR_THREE, Colors.TWO, Colors.ONE_OR_THREE), 1, n -> new int[] {n, 2});
  }
}
