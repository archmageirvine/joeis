package irvine.oeis.a335;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A335238 Numbers k such that the distinct parts of the k-th composition in standard order (A066099) are not pairwise coprime, where a singleton is not coprime unless it is (1).
 * @author Gregory Morse
 */
public class A335238 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335238() {
    super(1, p -> !CompositionParts.coprimeDistinct(p, false));
  }
}
