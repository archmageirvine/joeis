package irvine.oeis.a350;

import irvine.oeis.a287.A287965;

/**
 * A350197 a(n) is the smallest positive integer which can be represented as the sum of distinct nonzero hexagonal numbers in exactly n ways, or 0 if no such integer exists.
 * @author Gregory Morse
 */
public class A350197 extends A287965 {

  /** Construct the sequence. */
  public A350197() {
    super(k -> k * (2 * k - 1), k -> true, 4);
  }
}
