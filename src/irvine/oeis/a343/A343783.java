package irvine.oeis.a343;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000010;
import irvine.oeis.a053.A053589;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A343783 a(n) is the largest primorial number (A002110) which divides phi(n).
 * @author Gregory Morse
 */
public class A343783 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A343783() {
    super(1, DirectSequence.create(new A053589()), new A000010());
  }
}
