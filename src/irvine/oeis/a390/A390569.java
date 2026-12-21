package irvine.oeis.a390;

import irvine.oeis.FilterSequence;

/**
 * A390569 Odd Heinz numbers of multisets that are not the first sums of any nonempty multiset.
 * @author Gregory Morse
 */
public class A390569 extends FilterSequence {

  /** Construct the sequence. */
  public A390569() {
    super(1, new A390445(), k -> k.isOdd());
  }
}
