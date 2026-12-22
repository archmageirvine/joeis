package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A307539 Heinz numbers of square integer partitions, where the Heinz number of an integer partition (y_1,...,y_k) is prime(y_1)*...*prime(y_k).
 * @author Gregory Morse
 */
public class A307539 extends LambdaSequence {

  /** Construct the sequence. */
  public A307539() {
    super(0, n -> (Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Functions.PRIME.z(n)).pow(n));
  }
}
