package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165093 (Length of preperiodic part) + (length of cycle) of trajectory of n under iteration of the base-8 Kaprekar map in A165090.
 * Kaprekar map in A165090.
 * @author Gregory Morse
 */
public class A165093 extends LambdaSequence {

  /** Construct the sequence. */
  public A165093() {
    super(0, n -> Z.valueOf(KaprekarMap.orbit(8, Z.valueOf(n)).size()));
  }
}
