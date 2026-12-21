package irvine.oeis.a353;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a181.A181819;

/**
 * A353395 Numbers k such that the prime shadow of k equals the product of prime shadows of the prime indices of k.
 * @author Gregory Morse
 */
public class A353395 extends FilterPositionSequence {

  private static final A181819 SHADOW = new A181819();

  /** Construct the sequence. */
  public A353395() {
    super(1, 1, new A353394(), (n, v) -> SHADOW.a(n).equals(v));
  }
}
