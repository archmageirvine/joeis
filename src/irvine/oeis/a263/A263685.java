package irvine.oeis.a263;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000900;
import irvine.oeis.a000.A000902;
import irvine.oeis.a000.A000903;

/**
 * A263685 Number of inequivalent placements of n nonattacking rooks on n X n board up to rotations of the board.
 * @author Gregory Morse
 */
public class A263685 extends LambdaSequence {

  /** Construct the sequence. */
  public A263685() {
    this(DirectSequence.forceCreate(0, new A000900()), DirectSequence.forceCreate(0, new A000902()), DirectSequence.forceCreate(0, new A000903()));
  }

  private A263685(final DirectSequence a000900, final DirectSequence a000902, final DirectSequence a000903) {
    super(0, n ->
      a000903.a(Z.valueOf(n)).multiply(2).subtract(a000900.a(Z.valueOf(n))).subtract(a000902.a(new Q(n,
        2).floor())));
  }
}
