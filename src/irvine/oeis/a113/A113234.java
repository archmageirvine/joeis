package irvine.oeis.a113;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A113234 A113233(A113233(n)).
 * @author Gregory Morse
 */
public class A113234 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A113234() {
    super(1, DirectSequence.create(new A113233()), new A113233());
  }
}
