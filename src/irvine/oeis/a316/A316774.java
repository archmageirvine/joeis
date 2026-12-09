package irvine.oeis.a316;

import irvine.oeis.PreviousFrequencySequence;

/**
 * A316774 a(n) = n for n &lt; 2, a(n) = freq(a(n-1),n) + freq(a(n-2),n) for n &gt;= 2, where freq(i,j) is the number of times i appears in [a(0),a(1),...,a(j-1)].
 * number of times i appears in [a(0),a(1),...,a(j-1)].
 * @author Gregory Morse
 */
public class A316774 extends PreviousFrequencySequence {

  /** Construct the sequence. */
  public A316774() {
    super();
  }
}
