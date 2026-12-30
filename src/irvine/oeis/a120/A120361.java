package irvine.oeis.a120;

/**
 * A120361 Even refactorable numbers k such that the number r of odd divisors of k and the number s of even divisors of k are both odd divisors of k.
 * @author Gregory Morse
 */
public class A120361 extends A120350 {

  @Override
  protected long candidate(final long k) {
    // An odd number of odd divisors forces the odd part to be a square.
    // The parity of the even divisor count then requires twice a square.
    return Math.multiplyExact(2 * k, k);
  }
}
