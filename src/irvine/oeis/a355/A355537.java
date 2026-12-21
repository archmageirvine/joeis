package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartialProductSequence;

/**
 * A355537 Number of ways to choose a sequence of prime factors, one of each integer from 2 to n.
 * @author Gregory Morse
 */
public class A355537 extends PartialProductSequence {

  /** Construct the sequence. */
  public A355537() {
    super(1, new LambdaSequence(1, n -> n == 1 ? Z.ONE : Functions.OMEGA.z(n)));
  }
}
