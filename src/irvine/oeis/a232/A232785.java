package irvine.oeis.a232;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A232785 Number of (n+1)X(2+1) 0..2 arrays x(i,j) with row sums sum{j^3*x(i,j), j=1..2+1} nondecreasing, and column sums sum{i^3*x(i,j), i=1..n+1} nondecreasing.
 * column sums sum{i^3*x(i,j), i=1..n+1} nondecreasing.
 * @author Gregory Morse
 */
public class A232785 extends LambdaSequence {

  /** Construct the sequence. */
  public A232785() {
    super(1, new OrderedWeightedMargins(3, 2, 3, 3)::term);
  }
}
