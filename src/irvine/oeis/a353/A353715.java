package irvine.oeis.a353;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A353715 a(n) = b(n)+b(n+1), where b is A353709.
 * @author Gregory Morse
 */
public class A353715 extends PairTransformSequence {

  /** Construct the sequence. */
  public A353715() {
    super(0, new A353709(), new A353709().skip(1), (n, u, v) -> u.add(v));
  }
}
