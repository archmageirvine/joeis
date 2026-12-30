package irvine.oeis.a255;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A255934 Number of ways to write n as the sum of four unordered generalized octagonal numbers.
 * @author Gregory Morse
 */
public class A255934 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A255934() {
    super(0, 0, 4, k -> Predicates.SQUARE.is(3L * k + 1), false);
  }
}
