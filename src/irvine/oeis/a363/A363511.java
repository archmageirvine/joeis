package irvine.oeis.a363;

import irvine.math.z.Z;

/**
 * A363511 Number of partitions of [n] having exactly one parity change within their blocks.
 * @author Gregory Morse
 */
public class A363511 extends A363493 {

  /** Construct the sequence. */
  public A363511() {
    super(1);
  }

  @Override
  public Z next() {
    final Z[] row = nextRow();
    return row.length > 1 ? row[1] : Z.ZERO;
  }
}
