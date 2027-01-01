package irvine.oeis.a385;

/**
 * A385197 The number of integers k from 1 to n such that the greatest divisor of k that is a unitary divisor of n is a noncomposite number.
 * @author Gregory Morse
 */
public class A385197 extends A385196 {

  /** Construct the sequence. */
  public A385197() {
    super(true, e -> e == 1 ? 1 : 0);
  }
}
