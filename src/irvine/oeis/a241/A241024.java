package irvine.oeis.a241;

import irvine.oeis.a050.A050376;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A241024 S_11 sequence in partition of integers &gt; 1 described in A240521.
 * @author Gregory Morse
 */
public class A241024 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A241024() {
    super(1, (n, s) -> s[0].a(n).multiply(s[0].a(n + 2)).multiply(s[0].a(n + 3)),
      source(1, new A050376()));
  }
}
