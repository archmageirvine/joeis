package irvine.oeis.a131;

import irvine.oeis.a000.A000108;
import irvine.oeis.a031.A031286;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A131810 Additive persistence of Catalan numbers.
 * @author Gregory Morse
 */
public class A131810 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A131810() {
    super(0, new A000108(), new A031286()::a);
  }
}
