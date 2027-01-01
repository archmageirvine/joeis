package irvine.oeis.a353;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;

/**
 * A353355 Numbers k for which A353328(k) is equal to A353329(k).
 * @author Gregory Morse
 */
public class A353355 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A353355() {
    super(1, 1, new Combiner(new A353328(), new A353329(), Combiner.SUBTRACT), 0);
  }
}
