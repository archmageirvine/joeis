package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A110823 Weight enumerator of [32,6,16] Reed-Muller code RM(1,5).
 * @author Georg Fischer, Gregory Morse
 */
public class A110823 extends FiniteSequence {

  protected A110823(final int m) {
    // All nonconstant affine functions are balanced.
    super(0, FINITE, Z.ONE, Z.ONE.shiftLeft(m + 1).subtract(2), Z.ONE);
  }

  /** Construct the sequence. */
  public A110823() {
    this(5);
  }
}
