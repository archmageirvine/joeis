package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088633 P-n where P = smallest prime &gt; 2n.
 * @author Gregory Morse
 */
public class A088633 extends LambdaSequence {

  /** Construct the sequence. */
  public A088633() {
    super(0, n -> Functions.NEXT_PRIME.z(Z.TWO.multiply(n)).subtract(n));
  }
}
