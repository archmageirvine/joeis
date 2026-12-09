package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A372447 a(n) = A000523(A372443(n)); One less than the binary length of the n-th iterate of 27 with Reduced Collatz-function R.
 * Collatz-function R.
 * @author Gregory Morse
 */
public class A372447 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A372447() {
    super(0, new A372443(), v -> Z.valueOf(v.bitLength() - 1));
  }
}
