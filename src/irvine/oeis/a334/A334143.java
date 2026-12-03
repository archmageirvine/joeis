package irvine.oeis.a334;

import irvine.oeis.DirectSequence;
import irvine.oeis.a035.A035327;
import irvine.oeis.a175.A175329;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A334143 a(n) = bitwise NOR of prime(n) and prime(n+1).
 * @author Gregory Morse
 */
public class A334143 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A334143() {
    super(1, DirectSequence.create(new A035327()), new A175329());
  }
}
