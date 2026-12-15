package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202648
 * @author Gregory Morse
 */
public class A202648 extends ArraySelector {

  /** Construct the sequence. */
  public A202648() {
    super(1, new AdjacentLineSums(Rule.UNEQUAL, 1), 1, n -> new int[] {n, n});
  }
}
