package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A374220 a(n) = 1 if A374200(n) = 1, otherwise 0, where A374200 is the minimum value of A347381 that it obtains among unitary divisors of n larger than 1.
 * among unitary divisors of n larger than 1.
 * @author Gregory Morse
 */
public class A374220 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A374220() {
    super(1, new A374200(), v -> v.isOne() ? Z.ONE : Z.ZERO);
  }
}
