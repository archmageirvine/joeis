package irvine.oeis.a272;

import irvine.oeis.a271.A271876;

/**
 * A272341 Numbers n such that 6^n is not of the form (x^3 + y^3 + z^3) / 3 where x &gt; y &gt; z &gt; 0.
 * @author Georg Fischer, Gregory Morse
 */
public class A272341 extends A271876 {

  /** Construct the sequence. */
  public A272341() {
    super(6, 3, 3, true);
  }
}
