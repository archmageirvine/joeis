package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165054 (Length of preperiodic part) + (length of cycle) of trajectory of n under iteration of the base-6 Kaprekar map in A165051.
 * Kaprekar map in A165051.
 * @author Gregory Morse
 */
public class A165054 extends LambdaSequence {

  /** Construct the sequence. */
  public A165054() {
    super(0, n -> Z.valueOf(KaprekarMap.orbit(6, Z.valueOf(n)).size()));
  }
}
