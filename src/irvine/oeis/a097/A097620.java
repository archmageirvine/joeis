package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A097620 Numbers having more prime factors than their neighbors together.
 * @author Gregory Morse
 */
public class A097620 extends FilterSequence {

  /** Construct the sequence. */
  public A097620() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).compareTo(Functions.BIG_OMEGA.z(n.subtract(1)).add(Functions.BIG_OMEGA.z(n
        .add(1)))) > 0);
  }
}
