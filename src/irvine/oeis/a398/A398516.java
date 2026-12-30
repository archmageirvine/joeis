package irvine.oeis.a398;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a001.A001228;

/**
 * A398516 Orders of the sporadic simple groups, including the Tits group.
 * @author Gregory Morse
 */
public class A398516 extends UnionSequence {

  /** Construct the sequence. */
  public A398516() {
    super(1, new A001228(), new FiniteSequence(1, FiniteSequence.FINITE, Z.ONE.shiftLeft(11).multiply(27 * 25 * 13)));
  }
}
