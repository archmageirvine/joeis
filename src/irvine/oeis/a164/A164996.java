package irvine.oeis.a164;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A164996 (Length of preperiodic part) + (length of cycle) of trajectory of n under iteration of the base-3 Kaprekar map in A164993.
 * Kaprekar map in A164993.
 * @author Gregory Morse
 */
public class A164996 extends LambdaSequence {

  /** Construct the sequence. */
  public A164996() {
    super(0, n -> Z.valueOf(KaprekarMap.orbit(3, Z.valueOf(n)).size()));
  }
}
