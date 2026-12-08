package irvine.oeis.a374;

import irvine.oeis.a347.A347381;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A374215 a(n) = A347381(n) - A374214(n).
 * @author Gregory Morse
 */
public class A374215 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A374215() {
    this(new A374214());
  }

  private A374215(final A374214 proper) {
    super(1, new A347381(), (n, v) -> v.subtract(proper.a(n)));
  }
}
