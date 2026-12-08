package irvine.oeis.a168;

import irvine.math.function.Functions;
import irvine.oeis.a027.A027750;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A168017 Triangle read by rows in which row n lists the number of partitions of n into parts divisible by d, where d is a divisor of n listed in decreasing order.
 * d is a divisor of n listed in decreasing order.
 * @author Gregory Morse
 */
public class A168017 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A168017() {
    super(1, new A027750(), Functions.PARTITIONS::z);
  }
}
