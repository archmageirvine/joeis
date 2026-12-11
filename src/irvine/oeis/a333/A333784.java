package irvine.oeis.a333;

import irvine.oeis.a000.A000203;
import irvine.oeis.a332.A332994;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A333784 a(n) = sigma(n) - A332994(n).
 * @author Gregory Morse
 */
public class A333784 extends PairTransformSequence {

  /** Construct the sequence. */
  public A333784() {
    super(1, new A000203(), new A332994(), (n, s, c) -> s.subtract(c));
  }
}
