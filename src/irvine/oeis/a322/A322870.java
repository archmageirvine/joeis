package irvine.oeis.a322;

import irvine.oeis.a302.A302043;
import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A322870 Ordinal transform of A302043.
 * @author Gregory Morse
 */
public class A322870 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A322870() {
    super(1, new A302043());
  }
}
