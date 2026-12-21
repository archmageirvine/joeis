package irvine.oeis.a382;

/**
 * A382735 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) = n! * k! * [x^n * y^k] 1 / (exp(x) + exp(y) - exp(x+y))^3.
 * @author Gregory Morse
 */
public class A382735 extends A382734 {

  /** Construct the sequence. */
  public A382735() {
    super(3);
  }
}
