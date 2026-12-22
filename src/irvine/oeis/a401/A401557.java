package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a046.A046951;
import irvine.oeis.a206.A206369;

/**
 * A401557 Number of numbers k &lt; n not dividing n such that gcd(n,k) is a square.
 * @author Gregory Morse
 */
public class A401557 extends Combiner {

  /** Construct the sequence. */
  public A401557() {
    super(1, new A206369(), new A046951(), Z::subtract);
  }
}
