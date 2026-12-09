package irvine.oeis.a283;

import irvine.oeis.DirectSequence;
import irvine.oeis.a032.A032742;
import irvine.oeis.a266.A266646;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A283464 a(n) = A032742(A266646(n)).
 * @author Gregory Morse
 */
public class A283464 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A283464() {
    super(1, DirectSequence.create(new A032742()), new A266646());
  }
}
