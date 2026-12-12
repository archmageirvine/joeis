package irvine.oeis.a235;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235951
 * @author Gregory Morse
 */
public class A235951 extends ArraySelector {

  /** Construct the sequence. */
  public A235951() {
    super(1, new RankedBlockColorArray(3, 0, 0, 1, 0), 1, 1, n -> new int[] {n, 5}, true);
  }
}
