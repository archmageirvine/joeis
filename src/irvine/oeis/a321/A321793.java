package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321793 Josephus problem: Records in the rows of A321781.
 * @author Gregory Morse
 */
public class A321793 extends LambdaSequence {

  /** Construct the sequence. */
  public A321793() {
    super(2, n -> record(Math.toIntExact(n), 2));
  }

  /**
   * Largest, over survivor positions, of the least steps giving those survivors.
   * @param n number of people
   * @param minimum the least admissible step
   * @return the largest minimum
   */
  public static Z record(final int n, final int minimum) {
    final Z[] steps = A321781.minimumSteps(n, minimum);
    return steps[A321781.recordPosition(steps)];
  }
}
