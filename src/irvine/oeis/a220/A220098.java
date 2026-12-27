package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a053.A053615;

/**
 * A220098 Manhattan distances between 2n and 1 in the double spiral with positive integers and 1 at the center.
 * @author Gregory Morse
 */
public class A220098 extends LambdaSequence {

  /** Construct the sequence. */
  public A220098() {
    this(DirectSequence.forceCreate(0, new A053615()));
  }

  private A220098(final DirectSequence a053615) {
    super(1, n ->
      a053615.a(new Q(new Q(Functions.SQRT.z(Z.valueOf(n).multiply(8)).add(1), 2).floor().square(),
        2).floor().add(n)));
  }
}
