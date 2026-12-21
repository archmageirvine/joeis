package irvine.oeis.a382;

/**
 * A382736 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) = n! * k! * [x^n * y^k] 1 / (exp(x) + exp(y) - exp(x+y))^4.
 * @author Gregory Morse
 */
public class A382736 extends A382734 {

  /** Construct the sequence. */
  public A382736() {
    super(4);
  }
}
