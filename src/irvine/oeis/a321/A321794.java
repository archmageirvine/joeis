package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321794 Josephus problem: Positions of records in the rows of A321781.
 * @author Gregory Morse
 */
public class A321794 extends LambdaSequence {

  /** Construct the sequence. */
  public A321794() {
    super(2, n -> Z.valueOf(1 + A321781.recordPosition(A321781.minimumSteps(Math.toIntExact(n), 2))));
  }
}
