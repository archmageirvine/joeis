package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A351436 a(n) = n - A351168(n).
 * @author Gregory Morse
 */
public class A351436 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A351436() {
    super(1, new A351168(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
