package irvine.oeis.a337;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;

/**
 * A337565 Irregular triangle read by rows where row k is the sequence of maximal anti-run lengths in the k-th composition in standard order.
 * @author Gregory Morse
 */
public class A337565 extends CompositionPartArray {

  /** Construct the sequence. */
  public A337565() {
    super(0, p -> CompositionParts.antiRunLengths(p));
  }
}
