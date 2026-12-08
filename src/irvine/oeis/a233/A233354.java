package irvine.oeis.a233;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A233354 Number of (1+1)X(n+1) 0..3 arrays x(i,j) with row sums sum{x(i,j), j=1..n+1} nondecreasing, and column sums sum{i^2*x(i,j), i=1..1+1} nondecreasing.
 * sums sum{i^2*x(i,j), i=1..1+1} nondecreasing.
 * @author Gregory Morse
 */
public class A233354 extends LambdaSequence {

  /** Construct the sequence. */
  public A233354() {
    super(1, new OrderedWeightedMargins(2, 3, 2, 0)::term);
  }
}
