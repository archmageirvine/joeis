package irvine.oeis.a233;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A233361 Number of (n+1)X(2+1) 0..1 arrays x(i,j) with row sums sum{j*x(i,j), j=1..2+1} nondecreasing, and column sums sum{i^2*x(i,j), i=1..n+1} nondecreasing.
 * sums sum{i^2*x(i,j), i=1..n+1} nondecreasing.
 * @author Gregory Morse
 */
public class A233361 extends LambdaSequence {

  /** Construct the sequence. */
  public A233361() {
    super(1, new OrderedWeightedMargins(3, 1, 1, 2)::term);
  }
}
