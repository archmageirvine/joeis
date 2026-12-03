package irvine.oeis.a287;

import irvine.oeis.a286.A286787;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A287032 Column 2 of A286782.
 * @author Gregory Morse
 */
public class A287032 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A287032() {
    super(3, new A286787(), (n, v) -> v.multiply(2 * n - 1));
  }
}
