package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165074 (Length of preperiodic part) + (length of cycle) of trajectory of n under iteration of the base-7 Kaprekar map in A165071.
 * Kaprekar map in A165071.
 * @author Gregory Morse
 */
public class A165074 extends LambdaSequence {

  /** Construct the sequence. */
  public A165074() {
    super(0, n -> Z.valueOf(KaprekarMap.orbit(7, Z.valueOf(n)).size()));
  }
}
