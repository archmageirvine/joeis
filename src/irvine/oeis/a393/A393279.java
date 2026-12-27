package irvine.oeis.a393;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a330.A330942;

/**
 * A393279 Row 5 of A330942.
 * @author Gregory Morse
 */
public class A393279 extends LambdaSequence {

  private static final A330942 ARRAY = new A330942();

  /** Construct the sequence. */
  public A393279() {
    super(0, n -> ARRAY.a(5, n));
  }
}
