package irvine.oeis.a323;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.ToroidalArrayCounts;

/**
 * A323869 Number of aperiodic matrices of size n whose entries cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A323869 extends LambdaSequence {

  /** Construct the sequence. */
  public A323869() {
    super(1, n -> ToroidalArrayCounts.normalized(Math.toIntExact(n), true, false));
  }
}
