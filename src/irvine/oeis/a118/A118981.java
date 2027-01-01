package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.a104.A104509;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A118981 Triangle read by rows: T(n,k) = abs( A104509(n-1,n-k) ).
 * @author Gregory Morse
 */
public class A118981 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A118981() {
    super(1, new ReversedRowTriangle(new A104509()), Z::abs);
  }
}
