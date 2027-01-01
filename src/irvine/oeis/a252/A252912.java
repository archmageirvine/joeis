package irvine.oeis.a252;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a098.A098550;
import irvine.oeis.a251.A251555;

/**
 * A252912 Numbers m such that A098550(m) = A251555(m).
 * @author Gregory Morse
 */
public class A252912 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A252912() {
    super(1, 1, new Combiner(new A098550(), new A251555(), Combiner.SUBTRACT), 0);
  }
}
