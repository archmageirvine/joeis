package irvine.oeis.a253;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a075.A075167;
import irvine.oeis.a252.A252464;

/**
 * A253781 Numbers n for which A075167(n) = A252464(n).
 * @author Gregory Morse
 */
public class A253781 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A253781() {
    super(1, 1, new Combiner(new A075167(), new A252464(), Combiner.SUBTRACT), 0);
  }
}
