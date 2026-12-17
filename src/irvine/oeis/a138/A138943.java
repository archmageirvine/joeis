package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.a128.A128030;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138943 Primes of the form (16^k - 3^k)/13.
 * @author Georg Fischer
 */
public class A138943 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138943() {
    super(new A128030(), k -> Z.valueOf(16).pow(k.longValueExact()).subtract(Z.valueOf(3).pow(k.longValueExact())).divide(13));
  }
}
