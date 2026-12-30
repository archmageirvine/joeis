package irvine.oeis.a360;

import irvine.math.z.Z;

/**
 * A360650 Number of sets of nonempty words over binary alphabet with a total of n letters of which 2 are the first letter.
 * @author Gregory Morse
 */
public class A360650 extends A360634 {

  /** Construct the sequence. */
  public A360650() {
    super(true, 2);
  }

  @Override
  public Z next() {
    final Z[] row = nextRow();
    return row.length < 3 ? Z.ZERO : row[2];
  }
}
