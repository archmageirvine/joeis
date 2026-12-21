package irvine.oeis.a358;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A358330 By concatenating the standard compositions of each part of the a(n)-th standard composition, we get a weakly increasing sequence.
 * @author Gregory Morse
 */
public class A358330 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A358330() {
    super(1, p -> CompositionParts.decreasing(CompositionParts.reverse(CompositionParts.expandParts(p)), false));
  }
}
