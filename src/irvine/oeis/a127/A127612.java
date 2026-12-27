package irvine.oeis.a127;

/**
 * A127612 a(n) = denominator of the continued fraction which has the positive divisors of n as its terms. The terms are written in order from 1 for the integer part, to n for the final term of the continued fraction.
 * @author Gregory Morse
 */
public class A127612 extends A127611 {

  /** Construct the sequence. */
  public A127612() {
    super(DEN, false);
  }
}
