package irvine.oeis.a309;

import irvine.math.predicate.Predicates;
import irvine.oeis.partition.FixedPartTotals;

/**
 * A309481 Sum of the squarefree parts of the partitions of n into 6 parts.
 * @author Gregory Morse
 */
public class A309481 extends FixedPartTotals {

  /** Construct the sequence. */
  public A309481() {
    super(6, k -> Predicates.SQUARE_FREE.is(k) ? k : 0);
  }
}
