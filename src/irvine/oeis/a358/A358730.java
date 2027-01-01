package irvine.oeis.a358;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A358730 Positions of first appearances in A358729 (number of nodes minus node-height).
 * @author Gregory Morse
 */
public class A358730 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A358730() {
    super(1, 1, new A358729(), new HashSet<Z>()::add);
  }
}
