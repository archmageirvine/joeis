package irvine.oeis.a385;

/**
 * A385199 The number of integers k from 1 to n such that the greatest divisor of k that is either 1 or a prime power (A000961).
 * @author Gregory Morse
 */
public class A385199 extends A385196 {

  /** Construct the sequence. */
  public A385199() {
    super(true, e -> 1);
  }
}
