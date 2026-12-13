package irvine.oeis.a333;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A333228 Numbers k such that the distinct parts of the k-th composition in standard order (A066099) are pairwise coprime, where a singleton is not considered coprime unless it is (1).
 * @author Gregory Morse
 */
public class A333228 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A333228() {
    super(1, p -> CompositionParts.coprimeDistinct(p, false));
  }
}
