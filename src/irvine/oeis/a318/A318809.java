package irvine.oeis.a318;

import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A318809 Number of necklace permutations of the multiset of prime indices of n &gt; 1.
 * @author Gregory Morse
 */
public class A318809 extends HeinzWords {

  /** Construct the sequence. */
  public A318809() {
    super(p -> necklaces(CompositionParts.runLengths(p), false));
  }
}
