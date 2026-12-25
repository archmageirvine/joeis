package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.WythoffRows;

/**
 * A269725 a(n) = row number of extended Wythoff array (see A035513) which contains the sequence n times the Fibonacci numbers 1,2,3,5,8,13,21,... .
 * @author Gregory Morse
 */
public class A269725 extends LambdaSequence {

  private static Z row(final long n) {
    Z a = Z.valueOf(n);
    Z b = a.multiply2();
    while (true) {
      final Z[] position = WythoffRows.position(a);
      if (position[1].isOne() && WythoffRows.value(position[0].longValueExact(), 2).equals(b)) {
        return position[0].subtract(1);
      }
      final Z next = a.add(b);
      a = b;
      b = next;
    }
  }

  /** Construct the sequence. */
  public A269725() {
    super(1, A269725::row);
  }
}
