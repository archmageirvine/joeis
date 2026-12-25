package irvine.oeis.a300;

/**
 * A300481 Rectangular array read by antidiagonals: a(m,n) = 2 * Integral_{t&gt;=0} T_n((t-m)/2)*exp(-t)*dt, m&gt;=0, n&gt;=0, where T_n(x) is n-th Chebyshev polynomial of first kind.
 * @author Gregory Morse
 */
public class A300481 extends A300480 {
  /** Construct the sequence. */
  public A300481() {
    super(-1);
  }
}
