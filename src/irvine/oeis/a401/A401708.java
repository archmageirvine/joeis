package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A401708 a(n) = n / A401707(n), where A401707(n) is the largest unitary divisor d of n with gcd(d, sigma(d)) = 1.
 * @author Gregory Morse
 */
public class A401708 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A401708() {
    super(1, new A401707(), (n, d) -> Z.valueOf(n).divide(d));
  }
}
