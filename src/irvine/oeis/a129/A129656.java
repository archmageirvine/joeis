package irvine.oeis.a129;

import irvine.oeis.DivisorSumFilter;

/**
 * A129656 Infinitary abundant numbers: integers for which A126168 (n)&gt;n, or equivalently for which A049417 (n)&gt;2n.
 * @author Gregory Morse
 */
public class A129656 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A129656() {
    super(Type.INFINITARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n;
  }
}
