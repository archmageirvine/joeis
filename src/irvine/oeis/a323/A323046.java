package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.PairSumSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a003.A003586;

/**
 * A323046 Numbers that are neither 3-smooth nor a sum of two 3-smooth numbers.
 * @author Gregory Morse
 */
public class A323046 extends ComplementSequence {

  /** Construct the sequence. */
  public A323046() {
    super(1, Z.ONE, new UnionSequence(new A003586(), new PairSumSequence(new A003586())));
  }
}
