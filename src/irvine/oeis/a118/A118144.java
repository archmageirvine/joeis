package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A118144 Numbers of prime factors of l, where l is defined in A118534.
 * @author Gregory Morse
 */
public class A118144 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A118144() {
    super(1, new A118534(), k -> k.isZero() ? Z.ZERO : Functions.BIG_OMEGA.z(k));
  }
}
