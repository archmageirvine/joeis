package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.a054.A054655;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A177938 Triangle T(n,k) = (-1)^(k+n)*A054655(n,n-k), 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A177938 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A177938() {
    super(0, new ReversedRowTriangle(new A054655()), Z::abs);
  }
}
