package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A104385 Number of distinct partitions of triangular numbers n*(n+1)/2 into 3 parts for n&gt;=1.
 * @author Gregory Morse
 */
public class A104385 extends LambdaSequence {
  /** Construct the sequence. */
  public A104385() {
    super(1, n -> Functions.TRIANGULAR.z(n).subtract(3).square().add(3).divide(12));
  }
}
