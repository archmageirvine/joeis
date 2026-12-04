package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113089 Number of 3-tournament sequences: a(n) gives the number of increasing sequences of n positive integers (t_1,t_2,...,t_n) such that t_1 = 2 and t_i = 2 (mod 2) and t_{i+1} &lt;= 3*t_i for 1&lt;i&lt;n.
 * @author Gregory Morse
 */
public class A113089 extends TriangleSelector {

  /** Construct the sequence. */
  public A113089() {
    super(0, new A113088(), 0, n -> new int[] {n, 0});
  }
}
