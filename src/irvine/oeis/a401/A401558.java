package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a035.A035316;
import irvine.oeis.a390.A390808;

/**
 * A401558 Sum of the numbers k &lt; n not dividing n such that gcd(n,k) is a square.
 * @author Gregory Morse
 */
public class A401558 extends Combiner {

  /** Construct the sequence. */
  public A401558() {
    super(1, new A390808(), new A035316(), Z::subtract);
  }
}
