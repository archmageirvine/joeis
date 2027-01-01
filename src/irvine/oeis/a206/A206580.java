package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.RecordSequence;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A206580 Number of ones in the periodic part of the continued fraction of sqrt(n) for n in A206579.
 * @author Gregory Morse
 */
public class A206580 extends RecordSequence {

  /** Construct the sequence. */
  public A206580() {
    super(1, new LambdaSequence(2, n -> Z.valueOf(SquareRootPeriod.count(n, 1))));
  }
}
