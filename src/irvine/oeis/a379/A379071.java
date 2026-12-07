package irvine.oeis.a379;

import irvine.oeis.a377.A377091;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A379071 a(n) = |A377091[n]| - floor(n/2).
 * @author Gregory Morse
 */
public class A379071 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A379071() {
    super(0, new A377091(), (n, k) -> k.abs().subtract(n / 2));
  }
}
