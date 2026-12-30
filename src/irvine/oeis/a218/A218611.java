package irvine.oeis.a218;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A218611 Positions in A218787 and A218788 of successive distinct values.
 * @author Gregory Morse
 */
public class A218611 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A218611() {
    super(1, 1, new A218787(), new HashSet<Z>()::add);
  }
}
