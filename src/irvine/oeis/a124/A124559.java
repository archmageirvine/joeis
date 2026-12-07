package irvine.oeis.a124;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A124559 Derived from secondary diagonal of table A124550; a(n) = A124550(n+1,n)/(n+1).
 * @author Gregory Morse
 */
public class A124559 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A124559() {
    super(0, new A124558(), (n, v) -> v.divide(n + 1L));
  }
}
