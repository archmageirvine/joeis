package irvine.oeis.a233;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A233050 Number of (1+1)X(n+1) 0..2 arrays x(i,j) with row sums sum{j*x(i,j), j=1..n+1} nondecreasing, and column sums sum{i^2*x(i,j), i=1..1+1} nondecreasing.
 * sums sum{i^2*x(i,j), i=1..1+1} nondecreasing.
 * @author Gregory Morse
 */
public class A233050 extends LambdaSequence {

  /** Construct the sequence. */
  public A233050() {
    super(1, new OrderedWeightedMargins(2, 2, 2, 1)::term);
  }
}
