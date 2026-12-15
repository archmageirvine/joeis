package irvine.oeis.a178;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A178023 Number of permutations of 4 copies of 1..n with no element e[i&gt;=2]&lt;e[1+floor((i-2)/3)] (3-way heap).
 * @author Gregory Morse
 */
public class A178023 extends LambdaSequence {

  /** Construct the sequence. */
  public A178023() {
    super(1, n -> HeapCounts.count(n.intValue(), 3, 4));
  }
}
