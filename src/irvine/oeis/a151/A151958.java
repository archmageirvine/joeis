package irvine.oeis.a151;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A151958 Length of cycle mentioned in A151957.
 * @author Gregory Morse
 */
public class A151958 extends LambdaSequence {

  /** Construct the sequence. */
  public A151958() {
    super(2, n -> Z.valueOf(KaprekarMap.period(10, Z.TEN.pow(n - 1).add(2))));
  }
}
