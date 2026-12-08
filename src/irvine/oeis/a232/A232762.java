package irvine.oeis.a232;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedWeightedMargins;

/**
 * A232762 Number of (n+1)X(3+1) 0..3 arrays x(i,j) with row sums sum{j^4*x(i,j), j=1..3+1} nondecreasing, and column sums sum{i^4*x(i,j), i=1..n+1} nondecreasing.
 * column sums sum{i^4*x(i,j), i=1..n+1} nondecreasing.
 * @author Gregory Morse
 */
public class A232762 extends LambdaSequence {

  /** Construct the sequence. */
  public A232762() {
    super(1, new OrderedWeightedMargins(4, 3, 4, 4)::term);
  }
}
