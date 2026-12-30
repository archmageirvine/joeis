package irvine.oeis.a260;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A260254 Number of ways to write n as sum of two palindromes in decimal representation.
 * @author Gregory Morse
 */
public class A260254 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A260254() {
    super(0, 0, 2, k -> Predicates.PALINDROME.is(10, k), false);
  }
}
