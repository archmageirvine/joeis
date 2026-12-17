package irvine.oeis.a053;

import irvine.oeis.a005.A005350;

/**
 * A053757 a(n) = a(a(n-4))+a(n-a(n-4)) if n&gt;2 otherwise a(n)=1.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A053757 extends A005350 {

  /** Construct the sequence. */
  public A053757() {
    super(-1, 2, 4);
  }
}
