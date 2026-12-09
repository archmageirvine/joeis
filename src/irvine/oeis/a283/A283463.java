package irvine.oeis.a283;

import irvine.oeis.DirectSequence;
import irvine.oeis.a032.A032742;
import irvine.oeis.a266.A266645;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A283463 a(n) = A032742(A266645(n)).
 * @author Gregory Morse
 */
public class A283463 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A283463() {
    super(1, DirectSequence.create(new A032742()), new A266645());
  }
}
