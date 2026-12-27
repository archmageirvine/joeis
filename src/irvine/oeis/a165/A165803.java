package irvine.oeis.a165;

/**
 * A165803 Integers n such that the trajectory of n under repeated applications of the map k-&gt;(k-3)/2 is a chain of primes that reaches 2 or 3 (n itself need not be a prime).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A165803 extends A165802 {

  /** Construct the sequence. */
  public A165803() {
    super(3, true);
  }
}
