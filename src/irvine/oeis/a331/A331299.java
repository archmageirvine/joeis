package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.a241.A241909;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331299 a(n) = min(n, A241909(n)).
 * @author Gregory Morse
 */
public class A331299 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A331299() {
    super(1, new A241909(), (n, v) -> Z.valueOf(n).min(v));
  }
}
