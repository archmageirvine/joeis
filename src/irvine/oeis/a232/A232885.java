package irvine.oeis.a232;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A232885 Number of (n+1)X(2+1) 0..3 arrays x(i,j) with row sums sum{x(i,j), j=1..2+1} nondecreasing, and column sums sum{i*x(i,j), i=1..n+1} nondecreasing.
 * sums sum{i*x(i,j), i=1..n+1} nondecreasing.
 * @author Gregory Morse
 */
public class A232885 extends LambdaSequence {

  /** Construct the sequence. */
  public A232885() {
    super(1, new OrderedWeightedMargins(3, 3, 0, 1)::term);
  }
}
