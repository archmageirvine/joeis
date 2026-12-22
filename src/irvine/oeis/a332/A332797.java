package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A332797 Numbers whose smallest prime factor is 23.
 * @author Gregory Morse
 */
public class A332797 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A332797() {
    super(1, new FilterSequence(1, new A000027(), v -> v.gcd(Z.valueOf(9699690)).isOne()), v -> v
            .multiply(23));
  }
}
