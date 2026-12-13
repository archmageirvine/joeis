package irvine.oeis.a374;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;

/**
 * A374740 Irregular triangle read by rows where row n lists the leaders of weakly decreasing runs in the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A374740 extends CompositionPartArray {

  /** Construct the sequence. */
  public A374740() {
    super(0, p -> CompositionParts.runLeaders(p, RunType.NONINCREASING));
  }
}
