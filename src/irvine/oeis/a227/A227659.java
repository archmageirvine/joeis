package irvine.oeis.a227;

import irvine.oeis.triangle.ArraySelector;

/**
 * A227659 Number of lattice paths from {5}^n to {0}^n using steps that decrement one component by 1 such that for each point (p_1,p_2,...,p_n) we have abs(p_{i}-p_{i+1}) &lt;= 1.
 * @author Gregory Morse
 */
public class A227659 extends ArraySelector {

  /** Construct the sequence. */
  public A227659() {
    super(0, new A227655(), 0, 0, n -> new int[] {5, n}, true);
  }
}
