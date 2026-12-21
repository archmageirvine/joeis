package irvine.oeis.a382;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A382878 Set of positions of first appearances in A382857 (permutations of prime indices with equal run-lengths).
 * @author Gregory Morse
 */
public class A382878 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A382878() {
    super(1, 1, new A382857().skip(1), new HashSet<Z>()::add);
  }
}
