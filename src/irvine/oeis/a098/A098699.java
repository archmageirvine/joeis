package irvine.oeis.a098;

import irvine.oeis.a099.A099302;

/**
 * A098699 Anti-derivative of n: or the first occurrence of n in A003415, or zero if impossible.
 * @author Gregory Morse
 */
public class A098699 extends A099302 {

  /** Construct the sequence. */
  public A098699() {
    super(0, false, true);
  }

  @Override
  protected long update(final long previous, final long x) {
    return previous == 0 ? x : Math.min(previous, x);
  }
}
