package irvine.oeis.a393;

import irvine.oeis.Combiner;
import irvine.oeis.a391.A391844;

/**
 * A393068 a(n) = A391844(n) * A393067(n).
 * @author Gregory Morse
 */
public class A393068 extends Combiner {

  /** Construct the sequence. */
  public A393068() {
    super(1, new A391844(), new A393067(), MULTIPLY);
  }
}
