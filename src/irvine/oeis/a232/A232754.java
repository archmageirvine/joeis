package irvine.oeis.a232;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A232754 Number of (n+1)X(1+1) 0..3 arrays x(i,j) with row sums sum{j^3*x(i,j), j=1..1+1} nondecreasing, and column sums sum{i^3*x(i,j), i=1..n+1} nondecreasing.
 * column sums sum{i^3*x(i,j), i=1..n+1} nondecreasing.
 * @author Gregory Morse
 */
public class A232754 extends LambdaSequence {

  /** Construct the sequence. */
  public A232754() {
    super(1, new OrderedWeightedMargins(2, 3, 3, 3)::term);
  }
}
