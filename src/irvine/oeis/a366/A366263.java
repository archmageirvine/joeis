package irvine.oeis.a366;

import irvine.oeis.a005.A005940;
import irvine.oeis.a193.A193231;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366263 Doudna sequence permuted by Blue code: a(n) = A005940(1+A193231(n)).
 * @author Gregory Morse
 */
public class A366263 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366263() {
    this(new A005940());
  }

  private A366263(final A005940 doudna) {
    super(0, new A193231(), v -> doudna.a(v.add(1)));
  }
}
