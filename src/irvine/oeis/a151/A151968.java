package irvine.oeis.a151;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A151968 Length of cycle mentioned in A151967.
 * @author Gregory Morse
 */
public class A151968 extends LambdaSequence {

  /** Construct the sequence. */
  public A151968() {
    super(2, n -> Z.valueOf(KaprekarMap.period(10, Z.TEN.pow(n - 1).add(1))));
  }
}
