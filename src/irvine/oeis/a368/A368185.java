package irvine.oeis.a368;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A368185 Sorted list of positions of first appearances in A368183 (number of sets that can be obtained by choosing a different binary index of each binary index).
 * @author Gregory Morse
 */
public class A368185 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A368185() {
    super(1, 1, new A368183().skip(), new HashSet<Z>()::add);
  }
}
