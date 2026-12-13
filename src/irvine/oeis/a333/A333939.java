package irvine.oeis.a333;

import irvine.oeis.CompositionMultisetCounts;
import irvine.oeis.CompositionPartSequence;

/**
 * A333939 Number of multisets of compositions that can be shuffled together to obtain the k-th composition in standard order.
 * @author Gregory Morse
 */
public class A333939 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333939() {
    super(0, 0, p -> CompositionMultisetCounts.count(p, false));
  }
}
