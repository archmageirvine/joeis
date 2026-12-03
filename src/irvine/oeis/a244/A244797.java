package irvine.oeis.a244;

import irvine.oeis.DirectSequence;
import irvine.oeis.a032.A032741;
import irvine.oeis.a040.A040976;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A244797 Number of moduli m such that (prime(n) mod m) = 2.
 * @author Gregory Morse
 */
public class A244797 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A244797() {
    super(1, DirectSequence.create(new A032741()), new A040976());
  }
}
