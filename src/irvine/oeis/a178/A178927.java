package irvine.oeis.a178;

import irvine.math.predicate.Predicates;
import irvine.oeis.a089.A089333;

/**
 * A178927 Number of partitions into a triangular number of parts.
 * @author Gregory Morse
 */
public class A178927 extends A089333 {

  /** Construct the sequence. */
  public A178927() {
    super(0, Predicates.TRIANGULAR::is);
  }
}
