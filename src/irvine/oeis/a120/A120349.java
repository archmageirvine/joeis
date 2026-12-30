package irvine.oeis.a120;

/**
 * A120349 Refactorable numbers k such that the number of odd divisors r is odd, the number of even divisors s is even and both r and s are divisors of k.
 * @author Gregory Morse
 */
public class A120349 extends A120350 {

  @Override
  protected long candidate(final long k) {
    // An odd number of odd divisors forces the odd part to be a square.
    // The parity of the even divisor count then requires an even square.
    return Math.multiplyExact(4 * k, k);
  }
}
