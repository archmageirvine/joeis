package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165014 Length of preperiodic part of trajectory of n under iteration of the base-4 Kaprekar map in A165012.
 * @author Gregory Morse
 */
public class A165014 extends LambdaSequence {

  /** Construct the sequence. */
  public A165014() {
    super(0,
      n -> Z.valueOf(KaprekarMap.preperiod(4, KaprekarMap.orbit(4, Z.valueOf(n)))));
  }
}
