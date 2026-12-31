package irvine.oeis.a305;

import irvine.oeis.a078.A078898;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A305804 M\u00f6bius-transform of A078898.
 * @author Gregory Morse
 */
public class A305804 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A305804() {
    super(1, new A078898(), 1);
    super.next(); // Skip the term at 0.
  }
}
