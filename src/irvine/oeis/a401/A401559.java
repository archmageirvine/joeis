package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a056.A056595;
import irvine.oeis.a344.A344439;

/**
 * A401559 Number of numbers k &lt; n not dividing n such that gcd(n,k) is not a square.
 * @author Gregory Morse
 */
public class A401559 extends Combiner {

  /** Construct the sequence. */
  public A401559() {
    super(1, new A344439(), new A056595(), Z::subtract);
  }
}
