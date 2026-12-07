package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165084 Number of cycles of n-digit numbers (including fixed points) under the base-7 Kaprekar map A165071.
 * @author Gregory Morse
 */
public class A165084 extends LambdaSequence {

  /** Construct the sequence. */
  public A165084() {
    super(1,
      n -> Z.valueOf(KaprekarMap.cycles(7, n.intValue()).size()));
  }
}
