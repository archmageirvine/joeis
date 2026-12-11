package irvine.oeis.a168;

import irvine.oeis.a167.A167707;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A168496 The positions of non-single or nonisolated numbers in A001477.
 * @author Gregory Morse
 */
public class A168496 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A168496() {
    super(1, new A167707(), k -> k.add(1));
  }
}
