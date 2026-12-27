package irvine.oeis.a393;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003415;

/**
 * A393043 Numbers such that the least prime not dividing their arithmetic derivative is 3.
 * @author Gregory Morse
 */
public class A393043 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A393043() {
    super(2, new A003415().skip(2), d -> d.mod(2) == 0 && d.mod(3) != 0);
  }
}
