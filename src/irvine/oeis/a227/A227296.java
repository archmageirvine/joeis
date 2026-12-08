package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.oeis.BoundedPartSizePartitions;

/**
 * A227296 Number of partitions of n into parts &lt;= phi(n), where phi is Euler's totient function (cf. A000010).
 * @author Gregory Morse
 */
public class A227296 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A227296() {
    super(0, n -> n == 0 ? 0 : Functions.PHI.i(n), p -> true, true);
  }
}
