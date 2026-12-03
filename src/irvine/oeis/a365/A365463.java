package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.a356.A356867;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A365463 a(n) = gcd(n, A356867(n)), where A356867 is Sycamore's Doudna variant D(3).
 * @author Gregory Morse
 */
public class A365463 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A365463() {
    super(1, new A356867(), (n, v) -> v.gcd(Z.valueOf(n)));
  }
}
