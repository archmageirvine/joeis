package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322900 Number of integer partitions of n whose parts are all proper powers of the same number.
 * @author Gregory Morse
 */
public class A322900 extends LambdaSequence {

  /** Construct the sequence. */
  public A322900() {
    super(0, n -> n == 0 ? Z.ONE : A322968.count(n, false));
  }
}
