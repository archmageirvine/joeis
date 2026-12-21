package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.a000.A000142;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A276208 Position of n! in the joint ranking of {2^h} and {k!}, where h &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A276208 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A276208() {
    super(1, new A000142().skip(), (n, v) -> n == 1 ? Z.ONE : Z.valueOf(n + (long) v.bitLength() - 2));
  }
}
