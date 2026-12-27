package irvine.oeis.a393;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003415;

/**
 * A393045 Numbers such that the least prime not dividing their arithmetic derivative is 5.
 * @author Gregory Morse
 */
public class A393045 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A393045() {
    super(2, new A003415().skip(2), d -> d.mod(6) == 0 && d.mod(5) != 0);
  }
}
