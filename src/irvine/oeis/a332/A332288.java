package irvine.oeis.a332;

import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A332288 Number of unimodal permutations of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A332288 extends HeinzWords {

  /** Construct the sequence. */
  public A332288() {
    super(p -> unimodal(CompositionParts.runLengths(p), true));
  }
}
