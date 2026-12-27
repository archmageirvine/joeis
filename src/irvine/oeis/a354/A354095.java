package irvine.oeis.a354;

import irvine.oeis.a000.A000203;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A354095 a(n) = A354092(sigma(n)).
 * @author Gregory Morse
 */
public class A354095 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A354095() {
    super(1, new A354092(), new A000203());
  }
}
