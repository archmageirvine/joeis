package irvine.oeis.a211;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LyndonFactorSequence;

/**
 * A211100 Number of factors in Lyndon factorization of binary expansion of n.
 * @author Gregory Morse
 */
public class A211100 extends LambdaSequence {

  /** Construct the sequence. */
  public A211100() {
    super(0, n -> Z.valueOf(LyndonFactorSequence.binary(n, false, false, false).length), 1);
  }
}
