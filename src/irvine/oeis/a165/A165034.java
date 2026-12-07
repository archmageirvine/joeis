package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165034 Length of preperiodic part of trajectory of n under iteration of the base-5 Kaprekar map in A165032.
 * @author Gregory Morse
 */
public class A165034 extends LambdaSequence {

  /** Construct the sequence. */
  public A165034() {
    super(0,
      n -> Z.valueOf(KaprekarMap.preperiod(5, KaprekarMap.orbit(5, Z.valueOf(n)))));
  }
}
