package irvine.oeis.a333;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;

/**
 * A333769 Irregular triangle read by rows where row k is the sequence of run-lengths of the k-th composition in standard order.
 * @author Gregory Morse
 */
public class A333769 extends CompositionPartArray {

  /** Construct the sequence. */
  public A333769() {
    super(0, p -> CompositionParts.runLengths(p));
  }
}
