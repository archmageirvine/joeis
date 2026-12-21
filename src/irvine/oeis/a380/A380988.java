package irvine.oeis.a380;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a290.A290106;

/**
 * A380988 Sorted positions of first appearances in A290106 (product of prime indices divided by product of distinct prime indices).
 * @author Gregory Morse
 */
public class A380988 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A380988() {
    super(1, 1, new A290106(), new HashSet<Z>()::add);
  }
}
