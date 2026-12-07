package irvine.oeis.a151;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A151962 Length of preperiodic part of trajectory of n under iteration of the Kaprekar map in A151949.
 * @author Gregory Morse
 */
public class A151962 extends LambdaSequence {

  /** Construct the sequence. */
  public A151962() {
    super(0,
      n -> Z.valueOf(KaprekarMap.preperiod(10, KaprekarMap.orbit(10, Z.valueOf(n)))));
  }
}
