package irvine.oeis.a297;

/**
 * A297961 a(1) = number of 1-digit primes (that is, 4: 2,3,5,7); then a(n) = number of distinct n-digit prime numbers obtained by alternately left- and right-concatenating a digit to the a(n-1) primes obtained in the previous iteration.
 * @author Georg Fischer, Gregory Morse
 */
public class A297961 extends A297960 {

  /** Construct the sequence. */
  public A297961() {
    super(true);
  }
}
