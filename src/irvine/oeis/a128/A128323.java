package irvine.oeis.a128;

import irvine.math.z.Z;

/**
 * A128323 Column 2 of triangle A128320.
 * @author Gregory Morse
 */
public class A128323 extends A128320 {

  @Override
  public Z next() {
    Z[] row;
    do {
      row = nextRow();
    } while (row.length <= 2);
    return row[2];
  }
}
