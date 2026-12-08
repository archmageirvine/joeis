package irvine.oeis.a151;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A151963 (Length of preperiodic part) + (length of cycle) of trajectory of n under iteration of the Kaprekar map in A151949.
 * in A151949.
 * @author Gregory Morse
 */
public class A151963 extends LambdaSequence {

  /** Construct the sequence. */
  public A151963() {
    super(0, n -> Z.valueOf(KaprekarMap.orbit(10, Z.valueOf(n)).size()));
  }
}
