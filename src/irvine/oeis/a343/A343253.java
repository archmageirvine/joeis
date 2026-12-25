package irvine.oeis.a343;

/**
 * A343253 a(n) is the least k0 &lt;= n such that v_11(n), the 11-adic order of n, can be obtained by the formula: v_11(n) = log_11(n / L_11(k0, n)), where L_11(k0, n) is the lowest common denominator of the elements of the set S_11(k0, n) = {(1/n)*binomial(n, k), with 0 &lt; k &lt;= k0 such that k is not divisible by 11} or 0 if no such k0 exists.
 * @author Gregory Morse
 */
public class A343253 extends A343249 {

  /** Construct the sequence. */
  public A343253() {
    super(11);
  }
}
