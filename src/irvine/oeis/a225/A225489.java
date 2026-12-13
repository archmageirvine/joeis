package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a088.A088443;
import java.util.Arrays;

/**
 * A225489 Elimination order for the first person in a linear Josephus problem.
 * @author Gregory Morse
 */
public class A225489 extends LambdaSequence {

  /** Construct the sequence. */
  public A225489() {
    super(1, n -> Z.valueOf(Arrays.stream(A088443.eliminationOrder(Math.toIntExact(n), 2)).takeWhile(k -> k != 1).count() + 1));
  }
}
