package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a321.A321878;

/**
 * A325916 Number of partitions of n into colored blocks of equal parts with colors from a set of size n such that the block with largest parts has the first color.
 * the block with largest parts has the first color.
 * @author Gregory Morse
 */
public class A325916 extends LambdaSequence {

  /** Construct the sequence. */
  public A325916() {
    this(new A321878());
  }

  private A325916(final A321878 table) {
    super(0, n -> n == 0 ? Z.ONE : table.labeled(n.intValue(), n).divide(n));
  }
}
