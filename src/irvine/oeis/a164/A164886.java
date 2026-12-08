package irvine.oeis.a164;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A164886 (Length of preperiodic part) + (length of cycle) of trajectory of n under iteration of the base-2 Kaprekar map in A164884.
 * Kaprekar map in A164884.
 * @author Gregory Morse
 */
public class A164886 extends LambdaSequence {

  /** Construct the sequence. */
  public A164886() {
    super(0, n -> Z.valueOf(KaprekarMap.orbit(2, Z.valueOf(n)).size()));
  }
}
