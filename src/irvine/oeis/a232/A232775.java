package irvine.oeis.a232;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A232775 Number of (n+1)X(1+1) 0..2 arrays x(i,j) with row sums sum{j*x(i,j), j=1..1+1} nondecreasing, and column sums sum{i*x(i,j), i=1..n+1} nondecreasing.
 * sums sum{i*x(i,j), i=1..n+1} nondecreasing.
 * @author Gregory Morse
 */
public class A232775 extends LambdaSequence {

  /** Construct the sequence. */
  public A232775() {
    super(1, new OrderedWeightedMargins(2, 2, 1, 1)::term);
  }
}
