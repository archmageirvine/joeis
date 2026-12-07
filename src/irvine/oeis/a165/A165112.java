package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165112 Length of preperiodic part of trajectory of n under iteration of the base-9 Kaprekar map in A165110.
 * @author Gregory Morse
 */
public class A165112 extends LambdaSequence {

  /** Construct the sequence. */
  public A165112() {
    super(0,
      n -> Z.valueOf(KaprekarMap.preperiod(9, KaprekarMap.orbit(9, Z.valueOf(n)))));
  }
}
