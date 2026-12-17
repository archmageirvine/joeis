package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.a128.A128031;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138944 Primes of the form (17^k - 3^k)/14.
 * @author Georg Fischer
 */
public class A138944 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138944() {
    super(new A128031(), k -> Z.valueOf(17).pow(k.longValueExact()).subtract(Z.valueOf(3).pow(k.longValueExact())).divide(14));
  }
}
