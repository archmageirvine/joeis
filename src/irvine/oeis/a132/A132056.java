package irvine.oeis.a132;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a111.A111594;

/**
 * A132056 Triangle read by rows, the Bell transform of Product_{k=0..n} 7*k+1 without column 0.
 * @author Gregory Morse
 */
public class A132056 extends A111594 {

  /** Construct the sequence. */
  public A132056() {
    super(1, new LambdaSequence(0, n -> Integers.SINGLETON.product(0, n, j -> Z.valueOf(7L * j + 1))));
  }
}
