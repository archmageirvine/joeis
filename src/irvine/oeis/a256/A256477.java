package irvine.oeis.a256;

/**
 * A256477 Numbers n for which the number of primes in the range [prime(n)*prime(n+1), prime(n+1)^2] is less than or equal to the number of primes in the range [prime(n)^2, prime(n)*prime(n+1)].
 * @author Gregory Morse
 */
public class A256477 extends A256471 {

  /** Construct the sequence. */
  public A256477() {
    super(d -> d <= 0);
  }
}
