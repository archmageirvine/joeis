package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.InverseSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A206582 The least nonsquare number s having exactly n twos in the periodic part of the continued fraction of sqrt(s).
 * @author Gregory Morse
 */
public class A206582 extends InverseSequence {

  /** Construct the sequence. */
  public A206582() {
    super(0, 0, new LambdaSequence(2, n -> Z.valueOf(SquareRootPeriod.count(n, 2))), 2);
  }
}
