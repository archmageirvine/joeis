package irvine.oeis.a232;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A232793 Number of (n+1)X(4+1) 0..1 arrays x(i,j) with row sums sum{j^4*x(i,j), j=1..4+1} nondecreasing, and column sums sum{i^4*x(i,j), i=1..n+1} nondecreasing.
 * column sums sum{i^4*x(i,j), i=1..n+1} nondecreasing.
 * @author Gregory Morse
 */
public class A232793 extends LambdaSequence {

  /** Construct the sequence. */
  public A232793() {
    super(1, new OrderedWeightedMargins(5, 1, 4, 4)::term);
  }
}
