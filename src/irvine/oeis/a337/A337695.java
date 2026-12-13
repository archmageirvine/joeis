package irvine.oeis.a337;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A337695 Numbers k such that the distinct parts of the k-th composition in standard order (A066099) are not pairwise coprime, where a singleton is always considered coprime.
 * @author Gregory Morse
 */
public class A337695 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A337695() {
    super(1, p -> p.length > 0 && !CompositionParts.coprimeDistinct(p, true));
  }
}
