package irvine.oeis.a053;

import irvine.oeis.a005.A005350;

/**
 * A053759 a(n) = a(a(n-6))+a(n-a(n-6)) if n&gt;2 otherwise a(n)=1.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053759 extends A005350 {

  /** Construct the sequence. */
  public A053759() {
    super(-3, 2, 6);
  }
}
