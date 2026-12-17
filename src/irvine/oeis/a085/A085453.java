package irvine.oeis.a085;

import irvine.oeis.a059.A059930;

/**
 * A085453 Numbers n such that n^2 and n^3 together use only distinct digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A085453 extends A059930 {

  /** Construct the sequence. */
  public A085453() {
    super(n -> n * n, n -> n * n * n);
  }
}
