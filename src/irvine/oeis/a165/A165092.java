package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165092 Length of preperiodic part of trajectory of n under iteration of the base-8 Kaprekar map in A165090.
 * @author Gregory Morse
 */
public class A165092 extends LambdaSequence {

  /** Construct the sequence. */
  public A165092() {
    super(0,
      n -> Z.valueOf(KaprekarMap.preperiod(8, KaprekarMap.orbit(8, Z.valueOf(n)))));
  }
}
