package irvine.oeis.a354;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A354780 a(n) is the bitwise OR of (the binary expansions of) b(n+1) to b(2*n), where b is A354169.
 * @author Gregory Morse
 */
public class A354780 extends AffineSubsequence {

  /** Construct the sequence. */
  public A354780() {
    super(1, new A354757(), 2, 1);
  }
}
