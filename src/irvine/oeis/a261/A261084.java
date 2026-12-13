package irvine.oeis.a261;

import irvine.oeis.a219.A219645;
import irvine.oeis.a219.A219648;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A261084 a(n) = A219645(n) - A219648(n).
 * @author Gregory Morse
 */
public class A261084 extends PairTransformSequence {

  /** Construct the sequence. */
  public A261084() {
    super(0, new A219645(), new A219648(), (n, u, v) -> u.subtract(v));
  }
}
