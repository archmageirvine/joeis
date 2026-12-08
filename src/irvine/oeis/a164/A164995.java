package irvine.oeis.a164;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A164995 Length of preperiodic part of trajectory of n under iteration of the base-3 Kaprekar map in A164993.
 * @author Gregory Morse
 */
public class A164995 extends LambdaSequence {

  /** Construct the sequence. */
  public A164995() {
    super(0,
      n -> Z.valueOf(KaprekarMap.preperiod(3, KaprekarMap.orbit(3, Z.valueOf(n)))));
  }
}
