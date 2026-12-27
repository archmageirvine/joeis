package irvine.oeis.a125;

import irvine.oeis.LambdaSequence;

/**
 * A125807 Central terms of odd-indexed rows of triangle A125806: a(n) = A125806(2n+1,n).
 * @author Gregory Morse
 */
public class A125807 extends LambdaSequence {

  private static final A125806 TRIANGLE = new A125806();

  /** Construct the sequence. */
  public A125807() {
    super(0, n -> TRIANGLE.a(2L * n + 1, n));
  }
}
