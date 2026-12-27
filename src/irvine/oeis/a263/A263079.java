package irvine.oeis.a263;

import irvine.oeis.FilterPositionSequence;

/**
 * A263079 Numbers n for which there does not exist any x &gt; n such that A155043(x) &lt; A155043(n).
 * @author Gregory Morse
 */
public class A263079 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A263079() {
    super(1, 1, new A263078(), t -> t.signum() <= 0);
  }
}
