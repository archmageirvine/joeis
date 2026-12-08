package irvine.oeis.a246;

import irvine.oeis.a005.A005940;
import irvine.oeis.a135.A135141;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A246367 Permutation of natural numbers: a(n) = A005940(A135141(n)).
 * @author Gregory Morse
 */
public class A246367 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A246367() {
    this(new A005940());
  }

  private A246367(final A005940 value) {
    super(1, new A135141(), value::a);
  }
}
