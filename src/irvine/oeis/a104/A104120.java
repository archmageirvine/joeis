package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.a001.A001223;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A104120 a(n) = (prime(n + 1) - prime(n))/2 (mod 2).
 * @author Gregory Morse
 */
public class A104120 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A104120() {
    super(2, new A001223().skip(), d -> d.divide2().and(Z.ONE));
  }
}
