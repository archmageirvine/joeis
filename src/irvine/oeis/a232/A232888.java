package irvine.oeis.a232;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A232888 Number of (2+1)X(n+1) 0..3 arrays x(i,j) with row sums sum{x(i,j), j=1..n+1} nondecreasing, and column sums sum{i*x(i,j), i=1..2+1} nondecreasing.
 * sums sum{i*x(i,j), i=1..2+1} nondecreasing.
 * @author Gregory Morse
 */
public class A232888 extends LambdaSequence {

  /** Construct the sequence. */
  public A232888() {
    super(1, new OrderedWeightedMargins(3, 3, 1, 0)::term);
  }
}
