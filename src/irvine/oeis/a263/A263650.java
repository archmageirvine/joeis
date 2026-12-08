package irvine.oeis.a263;

import irvine.oeis.a098.A098550;

/**
 * A263650 A variation on A098550 (the Yellowstone permutation): a(n)=n for 1 &lt;= n &lt;= 3, a(4)=5; otherwise a(n) = smallest number not yet appearing in the sequence which is coprime to a(n-1) and not coprime to a(n-2).
 * a(n) = smallest number not yet appearing in the sequence which is coprime to a(n-1) and not coprime to a(n-2).
 * @author Gregory Morse
 */
public class A263650 extends A098550 {

  /** Construct the sequence. */
  public A263650() {
    super(Rule.PENULTIMATE, 1, 2, 3, 5);
  }
}
