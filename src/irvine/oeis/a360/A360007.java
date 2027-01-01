package irvine.oeis.a360;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PrependSequence;

/**
 * A360007 Positions of first appearances in the sequence giving the median of the prime indices of n (A360005(n)/2).
 * @author Gregory Morse
 */
public class A360007 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A360007() {
    super(1, 1, new PrependSequence(1, new A360005(), 1), new HashSet<Z>()::add);
  }
}
