package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252857
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A252857 extends ArraySelector {

  /** Construct the sequence. */
  public A252857() {
    super(1, new TripleColorOrbitArray(3, Colors.TWO, Colors.TWO, Colors.TWO, Colors.TWO), 1, n -> new int[] {n, 4});
  }
}
