package irvine.oeis.a256;

/**
 * A256475 Numbers n for which there are more primes in range [prime(n)^2, prime(n)*prime(n+1)] than in range [prime(n)*prime(n+1), prime(n+1)^2].
 * @author Gregory Morse
 */
public class A256475 extends A256471 {

  /** Construct the sequence. */
  public A256475() {
    super(d -> d < 0);
  }
}
