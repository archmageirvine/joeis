package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165053 Length of preperiodic part of trajectory of n under iteration of the base-6 Kaprekar map in A165051.
 * @author Gregory Morse
 */
public class A165053 extends LambdaSequence {

  /** Construct the sequence. */
  public A165053() {
    super(0,
      n -> Z.valueOf(KaprekarMap.preperiod(6, KaprekarMap.orbit(6, Z.valueOf(n)))));
  }
}
