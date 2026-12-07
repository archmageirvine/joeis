package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165045 Number of cycles of n-digit numbers (including fixed points) under the base-5 Kaprekar map A165032.
 * @author Gregory Morse
 */
public class A165045 extends LambdaSequence {

  /** Construct the sequence. */
  public A165045() {
    super(1, n -> Z.valueOf(KaprekarMap.cycles(5, n.intValue()).size()));
  }
}
