package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.PairSumSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a051.A051038;

/**
 * A323051 Numbers that cannot be written as a sum of two or fewer 11-smooth numbers (A051038).
 * @author Gregory Morse
 */
public class A323051 extends ComplementSequence {

  /** Construct the sequence. */
  public A323051() {
    super(1, Z.ONE, new UnionSequence(new A051038(), new PairSumSequence(new A051038())));
  }
}
