package irvine.oeis.a374;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;

/**
 * A374251 Irregular triangle read by rows where row n is the run-compression of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A374251 extends CompositionPartArray {

  /** Construct the sequence. */
  public A374251() {
    super(1, p -> CompositionParts.runLeaders(p, RunType.EQUAL));
  }
}
