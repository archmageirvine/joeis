package irvine.oeis.a261;

import irvine.oeis.a219.A219643;
import irvine.oeis.a219.A219648;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A261083 a(n) = A219648(n) - A219643(n).
 * @author Gregory Morse
 */
public class A261083 extends PairTransformSequence {

  /** Construct the sequence. */
  public A261083() {
    super(0, new A219648(), new A219643(), (n, u, v) -> u.subtract(v));
  }
}
