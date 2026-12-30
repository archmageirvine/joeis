package irvine.oeis.a374;

import irvine.oeis.a375.A375516;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A374663 Lexicographically earliest sequence of positive integers a(1), a(2), a(3), ... such that for any n &gt; 0, Sum_{k = 1..n} 1 / (k*a(k)) &lt; 1.
 * @author Gregory Morse
 */
public class A374663 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A374663() {
    super(1, new A375516(), (n, d) -> d.divide(n).add(1));
  }
}
