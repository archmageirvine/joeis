package irvine.oeis.a127;

/**
 * A127613 a(n) = denominator of the continued fraction which has the positive divisors of n as its terms. The terms are written in order from n for the integer part, to 1 for the final term of the continued fraction.
 * @author Gregory Morse
 */
public class A127613 extends A127611 {

  /** Construct the sequence. */
  public A127613() {
    super(DEN, true);
  }
}
