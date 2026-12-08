package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165103 Number of cycles of n-digit numbers (including fixed points) under the base-8 Kaprekar map A165090.
 * @author Gregory Morse
 */
public class A165103 extends LambdaSequence {

  /** Construct the sequence. */
  public A165103() {
    super(1,
      n -> Z.valueOf(KaprekarMap.cycles(8, n.intValue()).size()));
  }
}
