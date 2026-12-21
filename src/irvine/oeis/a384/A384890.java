package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A384890 Number of maximal anti-runs (increasing by more than 1) in the binary indices of n.
 * @author Gregory Morse
 */
public class A384890 extends LambdaSequence {

  /** Construct the sequence. */
  public A384890() {
    super(0, n -> n == 0 ? Z.ZERO : Z.valueOf(1 + Long.bitCount(n & (n >>> 1))));
  }
}
