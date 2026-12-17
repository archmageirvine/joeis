package irvine.oeis.a304;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304857 a(n) = A304400(n) / n^2 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A304857 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A304857() {
    super(1, new A304400().skip(1), (n, k) -> k.divide((long) n * n));
  }
}
