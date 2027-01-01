package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.InverseSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A206583 The least number s having exactly n threes in the continued fraction of sqrt(s).
 * @author Gregory Morse
 */
public class A206583 extends InverseSequence {

  /** Construct the sequence. */
  public A206583() {
    super(0, 0, new LambdaSequence(2, n -> Z.valueOf(SquareRootPeriod.count(n, 3))), 2);
  }
}
