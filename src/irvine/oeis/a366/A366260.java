package irvine.oeis.a366;

import irvine.oeis.a005.A005940;
import irvine.oeis.a303.A303767;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366260 Doudna sequence permuted by May code: a(n) = A005940(1+A303767(n)).
 * @author Gregory Morse
 */
public class A366260 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366260() {
    this(new A005940());
  }

  private A366260(final A005940 doudna) {
    super(0, new A303767(), v -> doudna.a(v.add(1)));
  }
}
