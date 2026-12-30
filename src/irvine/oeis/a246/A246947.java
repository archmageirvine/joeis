package irvine.oeis.a246;

/**
 * A246947 a(1)=30; for n &gt; 1, a(n) is the least integer not occurring earlier such that a(n) shares exactly three distinct prime divisors with a(n-1).
 * @author Gregory Morse
 */
public class A246947 extends A246946 {

  /** Construct the sequence. */
  public A246947() {
    super(3, 30);
  }
}
