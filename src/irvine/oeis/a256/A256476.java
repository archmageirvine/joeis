package irvine.oeis.a256;

/**
 * A256476 Numbers n for which there are more primes in range [prime(n)*prime(n+1), prime(n+1)^2] than in range [prime(n)^2, prime(n)*prime(n+1)].
 * @author Gregory Morse
 */
public class A256476 extends A256471 {

  /** Construct the sequence. */
  public A256476() {
    super(d -> d > 0);
  }
}
