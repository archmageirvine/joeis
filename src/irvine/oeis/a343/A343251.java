package irvine.oeis.a343;

/**
 * A343251 a(n) is the least k0 &lt;= n such that v_5(n), the 5-adic order of n, can be obtained by the formula: v_5(n) = log_5(n / L_5(k0, n)), where L_5(k0, n) is the lowest common denominator of the elements of the set S_5(k0, n) = {(1/n)*binomial(n, k), with 0 &lt; k &lt;= k0 such that k is not divisible by 5} or 0 if no such k0 exists.
 * @author Gregory Morse
 */
public class A343251 extends A343249 {

  /** Construct the sequence. */
  public A343251() {
    super(5);
  }
}
