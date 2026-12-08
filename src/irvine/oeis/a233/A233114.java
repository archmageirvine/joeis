package irvine.oeis.a233;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A233114 Number of (n+1)X(1+1) 0..2 arrays x(i,j) with row sums sum{x(i,j), j=1..1+1} nondecreasing, and column sums sum{i*x(i,j), i=1..n+1} nondecreasing.
 * sums sum{i*x(i,j), i=1..n+1} nondecreasing.
 * @author Gregory Morse
 */
public class A233114 extends LambdaSequence {

  /** Construct the sequence. */
  public A233114() {
    super(1, new OrderedWeightedMargins(2, 2, 0, 1)::term);
  }
}
