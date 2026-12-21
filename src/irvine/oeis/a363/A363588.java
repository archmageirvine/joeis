package irvine.oeis.a363;

import irvine.math.z.Z;

/**
 * A363588 Number of partitions of [n] having exactly two parity changes within their blocks.
 * @author Gregory Morse
 */
public class A363588 extends A363493 {

  /** Construct the sequence. */
  public A363588() {
    super(2);
  }

  @Override
  public Z next() {
    final Z[] row = nextRow();
    return row.length > 2 ? row[2] : Z.ZERO;
  }
}
