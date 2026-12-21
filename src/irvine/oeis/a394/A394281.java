package irvine.oeis.a394;

import irvine.math.z.Z;
import irvine.oeis.a387.A387082;

/**
 * A394281 Number of partitions of [n] whose set of block sizes equals [k] for k = A003056(n).
 * @author Gregory Morse
 */
public class A394281 extends A387082 {

  @Override
  public Z next() {
    final Z[] row = nextRow();
    return row[row.length - 1];
  }
}
