package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252921
 * @author Gregory Morse
 */
public class A252921 extends ArraySelector {

  /** Construct the sequence. */
  public A252921() {
    super(1, new TripleColorOrbitArray(4, Colors.TWO_OR_THREE, Colors.ONE_OR_TWO, Colors.TWO, Colors.TWO), 1, n -> new int[] {4, n});
  }
}
