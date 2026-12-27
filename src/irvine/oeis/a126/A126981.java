package irvine.oeis.a126;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A126981 Largest perfect square less than 2*10^n.
 * @author Gregory Morse
 */
public class A126981 extends LambdaSequence {

  /** Construct the sequence. */
  public A126981() {
    super(0, n -> Z.TEN.pow(n).multiply(2).sqrt().square());
  }
}
