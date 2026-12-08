package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165015 (Length of preperiodic part) + (length of cycle) of trajectory of n under iteration of the base-4 Kaprekar map in A165012.
 * Kaprekar map in A165012.
 * @author Gregory Morse
 */
public class A165015 extends LambdaSequence {

  /** Construct the sequence. */
  public A165015() {
    super(0, n -> Z.valueOf(KaprekarMap.orbit(4, Z.valueOf(n)).size()));
  }
}
