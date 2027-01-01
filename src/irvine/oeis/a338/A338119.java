package irvine.oeis.a338;

/**
 * A338119 Positive integers not congruent to 0 or 2 modulo 8 which cannot be written as x^2 + y^2 + z^2 + w^2 with x + y + 2*z a positive power of 4, where x, y, z, w are nonnegative integers.
 * @author Gregory Morse
 */
public class A338119 extends A338103 {

  /** Construct the sequence. */
  public A338119() {
    super(1, 2, n -> n % 8 != 0 && n % 8 != 2);
  }
}
