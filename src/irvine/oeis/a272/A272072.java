package irvine.oeis.a272;

import irvine.oeis.a271.A271876;

/**
 * A272072 Nonnegative integers n such that 10^n is not of the form x^3 + y^3 + z^3 where x &gt; y &gt; z &gt; 0.
 * @author Georg Fischer, Gregory Morse
 */
public class A272072 extends A271876 {

  /** Construct the sequence. */
  public A272072() {
    super(10, 1, 3, true);
  }
}
