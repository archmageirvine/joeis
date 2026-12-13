package irvine.oeis.a375;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;
import irvine.oeis.CompositionRankFilter;

/**
 * A375139 Numbers k such that the leaders of strictly increasing runs in the k-th composition in standard order are not weakly decreasing.
 * @author Gregory Morse
 */
public class A375139 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A375139() {
    super(1, p -> !CompositionParts.decreasing(CompositionParts.runLeaders(p, RunType.INCREASING), false));
  }
}
