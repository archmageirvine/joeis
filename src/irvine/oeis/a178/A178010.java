package irvine.oeis.a178;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A178010 Number of permutations of 1..n with no element e[i&gt;=2]&lt;e[1+floor((i-2)/5)] (5-way heap).
 * @author Gregory Morse
 */
public class A178010 extends LambdaSequence {

  /** Construct the sequence. */
  public A178010() {
    super(0, n -> HeapCounts.count(n.intValue(), 5));
  }
}
