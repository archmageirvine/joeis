package irvine.oeis.a219;

import irvine.oeis.DirectSequence;
import irvine.oeis.a035.A035336;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A219639 Numbers that occur only once in A219641.
 * @author Gregory Morse
 */
public class A219639 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A219639() {
    super(1, DirectSequence.create(new A219641()), new A035336());
  }
}
