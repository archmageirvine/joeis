package irvine.oeis.a344;

/**
 * A344535 For any number n with binary expansion Sum_{k = 1..m} 2^e_k (where 0 &lt;= e_1 &lt; ... &lt; e_m), a(n) = Product_{k = 1..m} prime(1+A025581(e_k))^2^A002262(e_k) (where prime(k) denotes the k-th prime number).
 * @author Gregory Morse
 */
public class A344535 extends A344534 {

  /** Construct the sequence. */
  public A344535() {
    super(true);
  }
}
