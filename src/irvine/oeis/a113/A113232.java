package irvine.oeis.a113;

import irvine.oeis.DirectSequence;
import irvine.oeis.a109.A109812;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A113232 A109812(A109812(n)).
 * @author Gregory Morse
 */
public class A113232 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A113232() {
    super(1, DirectSequence.create(new A109812()), new A109812());
  }
}
