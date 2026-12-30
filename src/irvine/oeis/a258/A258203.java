package irvine.oeis.a258;

import irvine.oeis.FilterNumberSequence;

/**
 * A258203 Natural numbers n that have the property that starting from k = n, the fixed point of the map k -&gt; floor(tan(k)) is strictly positive, and the smallest number encountered during the iteration is also strictly positive.
 * @author Gregory Morse
 */
public class A258203 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A258203() {
    super(1, 1, n -> A258202.accept(n, false));
  }
}
