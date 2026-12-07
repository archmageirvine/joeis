package irvine.oeis.a165;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165105 Number of n-digit fixed points under the base-8 Kaprekar map A165090.
 * @author Gregory Morse
 */
public class A165105 extends LambdaSequence {

  /** Construct the sequence. */
  public A165105() {
    super(1,
      n -> Z.valueOf(KaprekarMap.cycles(8, n.intValue()).stream().filter(c -> c.size() == 1).count()));
  }
}
