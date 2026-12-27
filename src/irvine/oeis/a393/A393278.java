package irvine.oeis.a393;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a330.A330942;

/**
 * A393278 Row 4 of A330942.
 * @author Gregory Morse
 */
public class A393278 extends LambdaSequence {

  private static final A330942 ARRAY = new A330942();

  /** Construct the sequence. */
  public A393278() {
    super(0, n -> ARRAY.a(4, n));
  }
}
