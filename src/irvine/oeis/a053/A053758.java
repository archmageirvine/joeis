package irvine.oeis.a053;

import irvine.oeis.a005.A005350;

/**
 * A053758 a(n) = a(a(n-5))+a(n-a(n-5)) if n&gt;2 otherwise a(n)=1.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053758 extends A005350 {

  /** Construct the sequence. */
  public A053758() {
    super(-2, 2, 5);
  }
}
