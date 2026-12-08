package irvine.oeis.a356;

import irvine.oeis.a347.A347879;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A356158 a(n) = gcd(n, A347879(n)).
 * @author Gregory Morse
 */
public class A356158 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A356158() {
    super(1, new A347879(), (n, v) -> v.gcd(n));
  }
}
