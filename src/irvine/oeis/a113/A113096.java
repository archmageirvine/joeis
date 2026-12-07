package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113096 Number of 4-tournament sequences: a(n) gives the number of increasing sequences of n positive integers (t_1,t_2,...,t_n) such that t_1 = 1 and t_i = 1 (mod 3) and t_{i+1} &lt;= 4*t_i for 1&lt;i&lt;n.
 * @author Gregory Morse
 */
public class A113096 extends TriangleSelector {

  /** Construct the sequence. */
  public A113096() {
    super(0, new A113095(), 0, n -> new int[] {n, 0});
  }
}
