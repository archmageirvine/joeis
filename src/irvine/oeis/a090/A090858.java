package irvine.oeis.a090;

import irvine.oeis.a000.A000009;
import irvine.oeis.gf.LambertPartitionConvolution;

/**
 * A090858 Number of partitions of n such that there is exactly one part which occurs twice, while all other parts occur only once.
 * @author Gregory Morse
 */
public class A090858 extends LambertPartitionConvolution {

  /** Construct the sequence. */
  public A090858() {
    super(new A000009(), Kind.ONE_DUPLICATE, 1);
  }
}
