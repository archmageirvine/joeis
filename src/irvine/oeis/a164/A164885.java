package irvine.oeis.a164;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A164885 Length of preperiodic part of trajectory of n under iteration of the base-2 Kaprekar map in A164884.
 * @author Gregory Morse
 */
public class A164885 extends LambdaSequence {

  /** Construct the sequence. */
  public A164885() {
    super(0,
      n -> Z.valueOf(KaprekarMap.preperiod(2, KaprekarMap.orbit(2, Z.valueOf(n)))));
  }
}
