package irvine.oeis.a382;

import irvine.oeis.triangle.OrderColoringGraphArray;

/**
 * A382363 Rectangular array read by antidiagonals, T(n,k) is the number of labeled digraphs on [n] along with a (coloring) function c:[n] -&gt; [k] such that for all u,v in [n], u-&gt;v implies u&lt;=v and c(u)&lt;=c(v), n&gt;=0, k&gt;=0.
 * @author Gregory Morse
 */
public class A382363 extends OrderColoringGraphArray {
  /** Construct the sequence. */
  public A382363() {
    super(Mode.WEAK, true);
  }
}
