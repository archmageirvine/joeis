package irvine.oeis.a356;

import irvine.oeis.a005.A005940;
import irvine.oeis.a347.A347381;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A356321 a(n) = A347381(A005940(1+n)).
 * @author Gregory Morse
 */
public class A356321 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A356321() {
    this(new A347381());
  }

  private A356321(final A347381 distance) {
    super(0, new A005940(), distance::a);
  }
}
