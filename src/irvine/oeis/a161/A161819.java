package irvine.oeis.a161;

import irvine.math.z.BinaryRunType;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161819 a(n) = the smallest integer &gt; n such that both n and a(n), when represented in binary, contain the same types of runs of 1's, the runs being in any order.
 * @author Gregory Morse
 */
public class A161819 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161819() {
    super(1, new A000027(), n -> BinaryRunType.successor(n, true));
  }
}
