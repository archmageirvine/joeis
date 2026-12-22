package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A332798 Numbers whose smallest prime factor is 19.
 * @author Gregory Morse
 */
public class A332798 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A332798() {
    super(1, new FilterSequence(1, new A000027(), v -> v.gcd(Z.valueOf(510510)).isOne()), v -> v
            .multiply(19));
  }
}
