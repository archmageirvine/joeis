package irvine.oeis.a286;

import irvine.math.predicate.Predicates;
import irvine.oeis.a089.A089333;

/**
 * A286141 Number of partitions of n into a squarefree number of parts.
 * @author Gregory Morse
 */
public class A286141 extends A089333 {

  /** Construct the sequence. */
  public A286141() {
    super(0, Predicates.SQUARE_FREE::is);
  }
}
