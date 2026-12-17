package irvine.oeis.a227;

import irvine.oeis.triangle.ArraySelector;

/**
 * A227672 Number of lattice paths from {n}^10 to {0}^10 using steps that decrement one component by 1 such that for each point (p_1,p_2,...,p_10) we have abs(p_{i}-p_{i+1}) &lt;= 1.
 * @author Gregory Morse
 */
public class A227672 extends ArraySelector {

  /** Construct the sequence. */
  public A227672() {
    super(0, new A227655(), 0, 0, n -> new int[] {n, 10}, true);
  }
}
