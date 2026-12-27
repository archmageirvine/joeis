package irvine.oeis.a161;

import irvine.math.group.CyclicGroup;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A161221 Consider necklaces with n beads, each black or white, where the n segments of cord between the beads are each colored red or green; a(n) is the number of different necklaces under the action of the dihedral group D_{2n}.
 * @author Gregory Morse
 */
public class A161221 extends LambdaSequence {

  /** Construct the sequence. */
  public A161221() {
    super(0, n -> necklaces(Math.toIntExact(n), 1));
  }

  static Z necklaces(final int n, final int bits) {
    if (n == 0) {
      return Z.ONE;
    }
    // A vertex reflection through two beads fixes no edges, and vice versa.
    final Z reflection;
    if ((n & 1) == 1) {
      reflection = Z.ONE.shiftLeft((bits + 1L) * (n / 2 + 1));
    } else {
      reflection = Z.ONE.shiftLeft(bits).add(2).shiftLeft((bits + 1L) * (n / 2) - 1);
    }
    return new CyclicGroup(n).cycleIndex().apply(bits + 1).toZ().add(reflection).divide2();
  }
}
