package irvine.oeis.a233;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A233373 Number of (n+1)X(2+1) 0..2 arrays x(i,j) with row sums sum{x(i,j), j=1..2+1} nondecreasing, and column sums sum{i^2*x(i,j), i=1..n+1} nondecreasing.
 * sums sum{i^2*x(i,j), i=1..n+1} nondecreasing.
 * @author Gregory Morse
 */
public class A233373 extends LambdaSequence {

  /** Construct the sequence. */
  public A233373() {
    super(1, new OrderedWeightedMargins(3, 2, 0, 2)::term);
  }
}
