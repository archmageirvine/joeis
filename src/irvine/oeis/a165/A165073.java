package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165073 Length of preperiodic part of trajectory of n under iteration of the base-7 Kaprekar map in A165071.
 * @author Gregory Morse
 */
public class A165073 extends LambdaSequence {

  /** Construct the sequence. */
  public A165073() {
    super(0,
      n -> Z.valueOf(KaprekarMap.preperiod(7, KaprekarMap.orbit(7, Z.valueOf(n)))));
  }
}
