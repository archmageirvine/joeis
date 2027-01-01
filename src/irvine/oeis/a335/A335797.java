package irvine.oeis.a335;

/**
 * A335797 a(n) = n! * [x^n] exp(Sum_{k=1..n, gcd(n,k) = 1} x^k / k!).
 * @author Gregory Morse
 */
public class A335797 extends A335088 {

  /** Construct the sequence. */
  public A335797() {
    super(false, false);
  }
}
