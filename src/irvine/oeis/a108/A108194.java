package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A108194 Numbers n such that the sum of the digits and the product of the digits have at least one common digit.
 * @author Gregory Morse
 */
public class A108194 extends FilterSequence {

  /** Construct the sequence. */
  public A108194() {
    super(1, new A001477(), n -> {
      final String sum = Functions.DIGIT_SUM.z(n).toString();
      return Functions.DIGIT_PRODUCT.z(n).toString().chars().anyMatch(c -> sum.indexOf(c) >= 0);
    });
  }
}
