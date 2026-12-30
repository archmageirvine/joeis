package irvine.oeis.a392;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a402.A402590;

/**
 * A392650 Sum-irreducible numbers. A number k &gt; 0 is sum-irreducible if no subset of its nontrivial divisors {1 &lt; d &lt; k : d | k} can sum to k.
 * @author Gregory Morse
 */
public class A392650 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A392650() {
    super(1, 1, new A402590(), 1);
  }
}
