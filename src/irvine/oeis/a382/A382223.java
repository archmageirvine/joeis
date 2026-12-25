package irvine.oeis.a382;

import irvine.oeis.triangle.OrderColoringGraphArray;

/**
 * A382223 Rectangular array read by antidiagonals: T(n,k) is the number of labeled digraphs on [n] along with a (coloring) function c:[n] -&gt; [k] with the property that for all u,v in [n], u-&gt;v implies u&lt;v and c(u)&lt;c(v), n&gt;=0, k&gt;=0.
 * @author Gregory Morse
 */
public class A382223 extends OrderColoringGraphArray {
  /** Construct the sequence. */
  public A382223() {
    super(Mode.STRICT, true);
  }
}
