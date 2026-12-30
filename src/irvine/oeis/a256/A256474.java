package irvine.oeis.a256;

/**
 * A256474 Numbers n for which there are at least as many primes in the range [prime(n)*prime(n+1), prime(n+1)^2] as in the range [prime(n)^2, prime(n)*prime(n+1)].
 * @author Gregory Morse
 */
public class A256474 extends A256471 {

  /** Construct the sequence. */
  public A256474() {
    super(d -> d >= 0);
  }
}
