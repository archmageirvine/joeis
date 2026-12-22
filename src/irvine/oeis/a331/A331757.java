package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331757 Number of edges in a figure made up of a row of n adjacent congruent rectangles upon drawing diagonals of all possible rectangles.
 * @author Gregory Morse
 */
public class A331757 extends LambdaSequence {

  /** Construct the sequence. */
  public A331757() {
    super(1, n ->
      Z.valueOf(n).equals(Z.ONE) ? Z.EIGHT : Z.valueOf(n).add(3).multiply(n).add(Integers.SINGLETON.sum(2,
        new Q(n, 2).floor().longValueExact(), i -> Functions.PHI.z(i).multiply(Z.valueOf(n).add(1)
        .subtract(i)).multiply(Z.valueOf(n).add(1).add(i)))).add(Integers.SINGLETON.sum(new Q(n,
        2).floor().add(1).longValueExact(), n, i -> Functions.PHI.z(i).multiply(Z.valueOf(n).add(1)
        .subtract(i)).multiply(Z.TWO.multiply(n).add(2).subtract(i)))).multiply(2));
  }
}
