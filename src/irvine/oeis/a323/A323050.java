package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.PairSumSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a002.A002473;

/**
 * A323050 Numbers that cannot be written as a sum of two or fewer 7-smooth numbers (A002473).
 * @author Gregory Morse
 */
public class A323050 extends ComplementSequence {

  /** Construct the sequence. */
  public A323050() {
    super(1, Z.ONE, new UnionSequence(new A002473(), new PairSumSequence(new A002473())));
  }
}
