package irvine.oeis.a382;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A382772 Set of positions of first appearances in A382771 (permutations of prime indices with distinct run-lengths).
 * @author Gregory Morse
 */
public class A382772 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A382772() {
    super(1, 1, new A382771(), new HashSet<Z>()::add);
  }
}
