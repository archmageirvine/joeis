package irvine.oeis.a225;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A225099 Number of ways n can be represented as a sum of two distinct nontrivial prime powers (numbers of the form p^k where p is a prime number and k &gt;= 2).
 * @author Gregory Morse
 */
public class A225099 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A225099() {
    super(0, 2, 2, k -> k > 1 && !Predicates.PRIME.is(k) && Predicates.PRIME_POWER.is(k), true);
  }
}
