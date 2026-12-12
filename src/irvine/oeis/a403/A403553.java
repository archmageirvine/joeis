package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403553
 * @author Gregory Morse
 */
public class A403553 extends LambdaSequence {

  /** Construct the sequence. */
  public A403553() {
    super(0, n -> Z.valueOf(n - 133).multiply(n).add(7567).multiply(n).subtract(238705)
      .multiply(n).add(4514620).multiply(n).subtract(51317050).multiply(n).add(323778084)
      .multiply(n).subtract(855600696).divide(72));
  }
}
