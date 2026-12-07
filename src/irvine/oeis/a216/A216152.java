package irvine.oeis.a216;

import irvine.oeis.DirectSequence;
import irvine.oeis.a018.A018252;
import irvine.oeis.a205.A205957;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A216152 A205957(n) where n is a nonprime number.
 * @author Gregory Morse
 */
public class A216152 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A216152() {
    super(1, DirectSequence.create(new A205957()), new A018252());
  }
}
