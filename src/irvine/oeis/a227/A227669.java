package irvine.oeis.a227;

import irvine.oeis.triangle.ArraySelector;

/**
 * A227669 Number of lattice paths from {n}^7 to {0}^7 using steps that decrement one component by 1 such that for each point (p_1,p_2,...,p_7) we have abs(p_{i}-p_{i+1}) &lt;= 1.
 * @author Gregory Morse
 */
public class A227669 extends ArraySelector {

  /** Construct the sequence. */
  public A227669() {
    super(0, new A227655(), 0, 0, n -> new int[] {n, 7}, true);
  }
}
