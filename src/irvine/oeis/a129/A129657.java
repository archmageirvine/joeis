package irvine.oeis.a129;

import irvine.oeis.DivisorSumFilter;

/**
 * A129657 Infinitary deficient numbers: integers for which A126168(n) &lt; n, or equivalently for which A049417(n) &lt; 2n.
 * @author Gregory Morse
 */
public class A129657 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A129657() {
    super(Type.INFINITARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum < 2 * n;
  }
}
