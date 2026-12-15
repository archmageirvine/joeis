package irvine.oeis.a178;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A178012 Number of permutations of 2 copies of 1..n with no element e[i&gt;=2]&lt;e[1+floor((i-2)/2)] (2-way heap).
 * @author Gregory Morse
 */
public class A178012 extends LambdaSequence {

  /** Construct the sequence. */
  public A178012() {
    super(1, n -> HeapCounts.count(n.intValue(), 2, 2));
  }
}
