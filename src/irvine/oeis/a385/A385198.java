package irvine.oeis.a385;

/**
 * A385198 The number of integers k from 1 to n such that the greatest divisor of k that is a unitary divisor of n is a prime power (A246655).
 * @author Gregory Morse
 */
public class A385198 extends A385196 {

  /** Construct the sequence. */
  public A385198() {
    super(false, e -> 1);
  }
}
