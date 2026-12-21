package irvine.oeis.a328;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A328451 Sorted positions of first appearances in A328219, where if n = A000040(i_1) * ... * A000040(i_k), then A328219(n) = LCM(1+i_1,...,1+i_k).
 * @author Gregory Morse
 */
public class A328451 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A328451() {
    super(1, 1, new A328219(), new HashSet<Z>()::add);
  }
}
