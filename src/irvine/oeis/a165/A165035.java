package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165035 (Length of preperiodic part) + (length of cycle) of trajectory of n under iteration of the base-5 Kaprekar map in A165032.
 * Kaprekar map in A165032.
 * @author Gregory Morse
 */
public class A165035 extends LambdaSequence {

  /** Construct the sequence. */
  public A165035() {
    super(0, n -> Z.valueOf(KaprekarMap.orbit(5, Z.valueOf(n)).size()));
  }
}
