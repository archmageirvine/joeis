package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.triangle.IteratedDispersion;
import java.util.List;

/**
 * A257505 Square array A(row,col): A(row,1) = A256450(row-1), and for col &gt; 1, A(row,col) = A255411(A(row,col-1)); Dispersion of factorial base shift A255411.
 * @author Gregory Morse
 */
public class A257505 extends IteratedDispersion {

  private static Z shifted(final Z n) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    Z value = Z.ZERO;
    for (int k = 0; k < digits.size(); ++k) {
      final Z d = digits.get(k);
      value = value.multiply(digits.size() - k + 2L).add(d.isZero() ? d : d.add(1));
    }
    return value.multiply2();
  }

  /** Construct the sequence. */
  public A257505() {
    super(A257505::shifted, false);
  }
}
