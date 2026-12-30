package irvine.oeis.a162;

import irvine.oeis.a140.A140460;

/**
 * A162842 a(1)=1, a(2)=2; for n &gt; 2, a(n) is the smallest m that has not yet appeared and is not divisible by any pairwise sum of a(1)..a(n-1).
 * @author Gregory Morse
 */
public class A162842 extends A140460 {

  /** Construct the sequence. */
  public A162842() {
    super(1, true);
  }
}
