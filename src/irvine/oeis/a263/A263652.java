package irvine.oeis.a263;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a181.A181391;

/**
 * A263652 Indices in A181391 (Van Eck's Sequence) where a new term first appears.
 * @author Gregory Morse
 */
public class A263652 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A263652() {
    super(1, 1, new A181391(), new HashSet<Z>()::add);
  }
}
