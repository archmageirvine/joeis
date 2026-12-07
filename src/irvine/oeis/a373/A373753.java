package irvine.oeis.a373;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a205.A205497;

/**
 * A373753 a(n) = Sum_{k=0..n-2} A205497(n, k) * (k mod 2).
 * @author Gregory Morse
 */
public class A373753 extends LambdaSequence {

  /** Construct the sequence. */
  public A373753() {
    super(0, n -> new A205497().paritySum(Math.toIntExact(n), 1));
  }
}
