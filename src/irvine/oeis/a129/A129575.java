package irvine.oeis.a129;

import irvine.oeis.DivisorSumFilter;

/**
 * A129575 Exponential abundant numbers: integers k for which A126164(k) &gt; k, or equivalently for which A051377(k) &gt; 2k.
 * @author Gregory Morse
 */
public class A129575 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A129575() {
    super(Type.EXPONENTIAL, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n;
  }
}
