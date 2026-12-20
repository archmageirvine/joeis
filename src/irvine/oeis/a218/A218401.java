package irvine.oeis.a218;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A218401 Triangular numbers composed of digits {0,7,9}.
 * @author Georg Fischer
 */
public class A218401 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A218401() {
    super(new A218402(), k -> k.multiply(k.add(1)).divide2());
  }
}
