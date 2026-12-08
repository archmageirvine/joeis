package irvine.oeis.a233;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A233058 Number of (n+1)X(1+1) 0..1 arrays x(i,j) with row sums sum{x(i,j), j=1..1+1} nondecreasing, and column sums sum{i*x(i,j), i=1..n+1} nondecreasing.
 * sums sum{i*x(i,j), i=1..n+1} nondecreasing.
 * @author Gregory Morse
 */
public class A233058 extends LambdaSequence {

  /** Construct the sequence. */
  public A233058() {
    super(1, new OrderedWeightedMargins(2, 1, 0, 1)::term);
  }
}
