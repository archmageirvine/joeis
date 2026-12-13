package irvine.oeis.a402;

import irvine.math.group.UnitSquareCosets;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a033.A033949;

/**
 * A402452 Numbers k in A033949 such that the minimal element of every coset of (Z/kZ)*^2 in (Z/kZ)* is 1 or prime, where (Z/kZ)* is the multiplicative group of integers modulo k and (Z/kZ)*^2 is the subgroup of squares.
 * @author Gregory Morse
 */
public class A402452 extends FilterSequence {

  /** Construct the sequence. */
  public A402452() {
    super(new A033949(), n -> {
      for (final Z k : UnitSquareCosets.representatives(n)) {
        if (!k.isOne() && !k.isProbablePrime()) {
          return false;
        }
      }
      return true;
    });
  }
}
