package irvine.oeis.a252;

import irvine.oeis.GreedyBitConflictSequence;

/**
 * A252867 a(n) = n if n &lt;= 2, otherwise the smallest number not occurring earlier having in its binary representation at least one bit in common with a(n-2), but none with a(n-1).
 * representation at least one bit in common with a(n-2), but none with a(n-1).
 * @author Gregory Morse
 */
public class A252867 extends GreedyBitConflictSequence {

  /** Construct the sequence. */
  public A252867() {
    super(Rule.DISJOINT);
  }
}
