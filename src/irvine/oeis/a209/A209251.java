package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a222.A222188;

/**
 * A209251 Number of n X n checkered tori, allowing rotation and/or reflection of the rows and/or the columns.
 * @author Gregory Morse
 */
public class A209251 extends LambdaSequence {

  /** Construct the sequence. */
  public A209251() {
    super(0, n -> n == 0 ? Z.ONE : A222188.count(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
