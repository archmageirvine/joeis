package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.RecordPositionSequence;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A206579 Numbers k such that the periodic part of the continued fraction of sqrt(k) has more ones than any smaller k.
 * @author Gregory Morse
 */
public class A206579 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A206579() {
    super(1, 2, new LambdaSequence(2, n -> Z.valueOf(SquareRootPeriod.count(n, 1))));
  }
}
