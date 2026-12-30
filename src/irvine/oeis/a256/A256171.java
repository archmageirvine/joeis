package irvine.oeis.a256;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A256171 Number of ways to write n as the sum of three unordered generalized heptagonal numbers.
 * @author Gregory Morse
 */
public class A256171 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A256171() {
    super(0, 0, 3, k -> Predicates.SQUARE.is(40L * k + 9), false);
  }
}
