package irvine.oeis.a232;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A232884 Number of (n+1)X(1+1) 0..3 arrays x(i,j) with row sums sum{x(i,j), j=1..1+1} nondecreasing, and column sums sum{i*x(i,j), i=1..n+1} nondecreasing.
 * sums sum{i*x(i,j), i=1..n+1} nondecreasing.
 * @author Gregory Morse
 */
public class A232884 extends LambdaSequence {

  /** Construct the sequence. */
  public A232884() {
    super(1, new OrderedWeightedMargins(2, 3, 0, 1)::term);
  }
}
