package irvine.oeis.a249;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A249149 One more than positions of records in A249442.
 * @author Gregory Morse
 */
public class A249149 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A249149() {
    super(1, new A249440(), t -> t.add(1));
  }
}
