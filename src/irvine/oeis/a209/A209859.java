package irvine.oeis.a209;

import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryIndexTransforms;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A209859 Rewrite the binary expansion of n from the most significant end, 1 -&gt; 1, 0+1 (one or more zeros followed by one) -&gt; 0, drop the trailing zeros of the original n.
 * @author Gregory Morse
 */
public class A209859 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A209859() {
    super(0, new A001477(), BinaryIndexTransforms::compact);
  }
}
