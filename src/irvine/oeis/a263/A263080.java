package irvine.oeis.a263;

import irvine.oeis.FilterPositionSequence;

/**
 * A263080 Numbers n for which there exists x &gt; n such that A155043(x) &lt; A155043(n); numbers n for which A263078(n) is positive.
 * @author Gregory Morse
 */
public class A263080 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A263080() {
    super(1, 1, new A263078(), t -> t.signum() > 0);
  }
}
