package irvine.oeis.a385;

/**
 * A385200 The sum of the exponents e for the integers k from 1 to n such that the greatest divisor of k that is a unitary divisor of n is a prime power p^e.
 * @author Gregory Morse
 */
public class A385200 extends A385196 {

  /** Construct the sequence. */
  public A385200() {
    super(false, e -> e);
  }
}
