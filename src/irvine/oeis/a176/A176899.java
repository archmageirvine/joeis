package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A176899 Squares n with digit 1 that remain positive square after  omitting all 1's from n.
 * @author Gregory Morse
 */
public class A176899 extends FilterSequence {

  /** Construct the sequence. */
  public A176899() {
    super(1, new LambdaSequence(1, n -> Z.valueOf(n).square()), p -> {
      final String s = p.toString();
      final String t = s.replace("1", "");
      final Z value = DigitEdits.number(t);
      return t.length() < s.length() && !value.isZero() && value.isSquare();
    });
  }
}
