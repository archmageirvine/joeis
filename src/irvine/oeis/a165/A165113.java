package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165113 (Length of preperiodic part) + (length of cycle) of trajectory of n under iteration of the base-9 Kaprekar map in A165110.
 * Kaprekar map in A165110.
 * @author Gregory Morse
 */
public class A165113 extends LambdaSequence {

  /** Construct the sequence. */
  public A165113() {
    super(0, n -> Z.valueOf(KaprekarMap.orbit(9, Z.valueOf(n)).size()));
  }
}
