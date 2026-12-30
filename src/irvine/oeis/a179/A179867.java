package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A179867 "Recurrence function" for Thue-Morse infinite word A010060.
 * @author Gregory Morse
 */
public class A179867 extends LambdaSequence {

  /** Construct the sequence. */
  public A179867() {
    super(1, n -> Z.valueOf(Long.highestOneBit(n - 2)).multiply(9).add(n - 1), 3, 9);
  }
}
