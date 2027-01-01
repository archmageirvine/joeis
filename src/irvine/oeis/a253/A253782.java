package irvine.oeis.a253;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a075.A075167;
import irvine.oeis.a252.A252464;

/**
 * A253782 Numbers n for which A075167(n) &lt;&gt; A252464(n).
 * @author Gregory Morse
 */
public class A253782 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A253782() {
    super(1, 1, new Combiner(new A075167(), new A252464(), Combiner.SUBTRACT), v -> !v.isZero());
  }
}
