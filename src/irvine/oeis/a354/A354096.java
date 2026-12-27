package irvine.oeis.a354;

import irvine.oeis.transform.DirectTransformSequence;

/**
 * A354096 a(n) = A354092(sigma(A354091(n))).
 * @author Gregory Morse
 */
public class A354096 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A354096() {
    super(1, new A354092(), new A354093());
  }
}
