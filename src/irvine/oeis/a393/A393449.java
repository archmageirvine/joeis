package irvine.oeis.a393;

import irvine.oeis.Combiner;
import irvine.oeis.a392.A392177;
import irvine.oeis.a392.A392178;

/**
 * A393449 A392178(n) - A392177(n).
 * @author Gregory Morse
 */
public class A393449 extends Combiner {

  /** Construct the sequence. */
  public A393449() {
    super(0, new A392178(), new A392177(), SUBTRACT);
  }
}
