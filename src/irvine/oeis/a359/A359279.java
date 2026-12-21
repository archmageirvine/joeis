package irvine.oeis.a359;

import irvine.oeis.a000.A000041;
import irvine.oeis.a000.A000217;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A359279 Irregular triangle T(n,k) (n&gt;=1, k&gt;=1) read by rows in which the length of row n equals the partition number A000041(n-1) and every column k gives the positive triangular numbers A000217.
 * @author Gregory Morse
 */
public class A359279 extends RepeatedColumns {

  /** Construct the sequence. */
  public A359279() {
    super(1, new A000041(), new A000217().skip(1));
  }
}
