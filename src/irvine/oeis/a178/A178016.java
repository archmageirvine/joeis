package irvine.oeis.a178;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A178016 Number of permutations of 2 copies of 1..n with no element e[i&gt;=2]&lt;e[1+floor((i-2)/6)] (6-way heap).
 * @author Gregory Morse
 */
public class A178016 extends LambdaSequence {

  /** Construct the sequence. */
  public A178016() {
    super(1, n -> HeapCounts.count(n.intValue(), 6, 2));
  }
}
