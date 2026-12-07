package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165006 Number of cycles of n-digit numbers (including fixed points) under the base-3 Kaprekar map A164993.
 * @author Gregory Morse
 */
public class A165006 extends LambdaSequence {

  /** Construct the sequence. */
  public A165006() {
    super(1, n -> Z.valueOf(KaprekarMap.cycles(3, n.intValue()).size()));
  }
}
