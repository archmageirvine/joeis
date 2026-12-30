package irvine.oeis.a344;

import irvine.oeis.FilterSequence;
import irvine.oeis.a343.A343376;

/**
 * A344709 Terms of A343376 that are divisible by their indices.
 * @author Gregory Morse
 */
public class A344709 extends FilterSequence {

  /** Construct the sequence. */
  public A344709() {
    super(1, new A343376(), 0, (n, t) -> n > 0 && t.mod(n) == 0);
  }
}
