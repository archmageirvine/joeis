package irvine.oeis.a097;

import irvine.oeis.a003.A003617;
import irvine.oeis.a003.A003618;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A097515 a(n) = (largest prime &lt; 10^n) + (smallest prime &gt; 10^n).
 * @author Gregory Morse
 */
public class A097515 extends PairTransformSequence {

  /** Construct the sequence. */
  public A097515() {
    super(1, new A003618(), new A003617().skip(1), (n, u, v) -> u.add(v));
  }
}
