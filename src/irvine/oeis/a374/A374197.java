package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A374197 a(n) is 1 if the minimum value of A017666 that it obtains among divisors of n larger than 1 is 1, otherwise 0. By convention a(1) = 1.
 * @author Gregory Morse
 */
public class A374197 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A374197() {
    super(1, new A374196(), t -> t.isOne() ? Z.ONE : Z.ZERO);
  }
}
