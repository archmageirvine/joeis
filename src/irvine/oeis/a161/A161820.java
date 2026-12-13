package irvine.oeis.a161;

import irvine.math.z.BinaryRunType;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161820 a(n) is the smallest positive integer such that both n and a(n), when represented in binary, contain the same types of runs of 1's, the runs being in any order.
 * @author Gregory Morse
 */
public class A161820 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161820() {
    super(1, new A000027(), n -> BinaryRunType.least(n, true));
  }
}
