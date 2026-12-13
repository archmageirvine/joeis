package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.a032.A032020;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A351017 Number of binary words of length n with all distinct run-lengths.
 * @author Gregory Morse
 */
public class A351017 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A351017() {
    super(new A032020(), (n, t) -> n == 0 ? Z.ONE : t.multiply2());
  }
}
