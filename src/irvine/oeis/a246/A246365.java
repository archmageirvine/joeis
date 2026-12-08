package irvine.oeis.a246;

import irvine.oeis.a005.A005940;
import irvine.oeis.a135.A135141;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A246365 Permutation of natural numbers: a(n) = A135141(A005940(n)).
 * @author Gregory Morse
 */
public class A246365 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A246365() {
    this(new A135141());
  }

  private A246365(final A135141 value) {
    super(1, new A005940(), value::a);
  }
}
