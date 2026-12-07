package irvine.oeis.a373;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a205.A205497;

/**
 * A373752 a(n) = Sum_{k=0..n-2} A205497(n, k) * (1 - k mod 2) if n &gt;= 2, a(0) = a(1) = 1.
 * @author Gregory Morse
 */
public class A373752 extends LambdaSequence {

  /** Construct the sequence. */
  public A373752() {
    super(0, n -> new A205497().paritySum(Math.toIntExact(n), 0));
  }
}
