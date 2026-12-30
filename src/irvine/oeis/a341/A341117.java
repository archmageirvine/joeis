package irvine.oeis.a341;

/**
 * A341117 a(n) = Sum_{i+j&gt;=m+1} d_i * d_j, where d_1 &lt; ... &lt; d_m are the divisors of n.
 * @author Gregory Morse
 */
public class A341117 extends A341038 {

  /** Construct the sequence. */
  public A341117() {
    super(true);
  }
}
