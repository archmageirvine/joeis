package irvine.oeis.a304;

import irvine.oeis.a175.A175851;
import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A304106 Ordinal transform of A175851.
 * @author Gregory Morse
 */
public class A304106 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A304106() {
    super(1, new A175851());
  }
}
